package sample.controller;

import javafx.concurrent.Task; 

import sample.model.Course;
import sample.service.CourseService; 
import sample.service.SeatRegistrationService;
import sample.util.AlertHelper;
import sample.view.RegistrationDeskView; 

public class RegistrationDeskController {

    private final SeatRegistrationService seatService;
    private final CourseService courseService; 
    private final RegistrationDeskView view; 

    public RegistrationDeskController( 
            SeatRegistrationService seatService,
            CourseService courseService,
            String deskName) {
        this.seatService = seatService;
        this.courseService = courseService; 
        this.view = new RegistrationDeskView(deskName);

        view.setCourses(courseService.getAll());
        setupCourseSelection();
        setupRegisterButton();
    }

    public void show() {
        view.getStage().show();
    }

    private void setupCourseSelection() {
        view.getCourseComboBox().setOnAction(event -> updateSeats());
    }

    private void updateSeats() { 
        Course course = view.getCourseComboBox().getValue();
        if (course == null) {
            view.getSeatsLabel().setText("Seats: -");
            return;
        }
        int taken = seatService.seatsTaken(course.getCode());
        view.getSeatsLabel().setText(
                "Seats: " + taken + " / " + course.getCapacity());
    }

    private void setupRegisterButton() {
        view.getRegisterButton()
                .setOnAction(event -> processRegistration());
    }

    private void processRegistration() {
        Course course = view.getCourseComboBox().getValue();
        if (course == null) {
            AlertHelper.showError("Select Course",
                    "Please select a course.");
            return;
        }

        int studentId;
        try {
            studentId = Integer.parseInt(
                    view.getStudentIdField().getText().trim());
        } catch (NumberFormatException e) {
            AlertHelper.showError("Invalid Data",
                    "Student ID must be a number.");
            return;
        }

        String courseCode = course.getCode();
        boolean useSync = view.getWithSyncRadio().isSelected();

        Task<String> task = new Task<String>() {
            @Override
            protected String call() {
                return seatService.register(
                        studentId, courseCode, useSync);
            }
        };

        view.getRegisterButton().setDisable(true);

        task.setOnSucceeded(event -> {
            view.getRegisterButton().setDisable(false);
            String error = task.getValue();
            if (error == null) {
                AlertHelper.showInfo("Registered",
                        "Student " + studentId + " registered in "
                                + courseCode + ".");
            } else {
                AlertHelper.showError("Registration Failed", error);
            }
            updateSeats();
        });

        task.setOnFailed(event -> {
            view.getRegisterButton().setDisable(false);
            AlertHelper.showError("Error",
                    "An error occurred during registration.");
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
