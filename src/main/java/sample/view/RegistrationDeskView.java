package sample.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button; 
import javafx.scene.control.ComboBox; 
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import sample.model.Course;

import java.util.List;

public class RegistrationDeskView { 

    private final Stage stage;
    private final ComboBox<Course> courseComboBox;
    private final TextField studentIdField;
    private final Label seatsLabel; 
    private final RadioButton withoutSyncRadio;
    private final RadioButton withSyncRadio;
    private final Button registerButton;

    public RegistrationDeskView(String deskName) {
        stage = new Stage();

        courseComboBox = new ComboBox<>();
        courseComboBox.setPromptText("Select Course");
        courseComboBox.setMaxWidth(Double.MAX_VALUE);

        studentIdField = new TextField();
        studentIdField.setPromptText("Student ID (number)");

        seatsLabel = new Label("Seats: -");

        ToggleGroup group = new ToggleGroup();
        withoutSyncRadio = new RadioButton("Without Synchronization");
        withSyncRadio = new RadioButton("With Synchronization");
        withoutSyncRadio.setToggleGroup(group);
        withSyncRadio.setToggleGroup(group);
        withoutSyncRadio.setSelected(true);

        registerButton = new Button("Register Student");
        registerButton.setMaxWidth(Double.MAX_VALUE);

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.add(new Label("Course:"), 0, 0);
        form.add(courseComboBox, 1, 0);
        form.add(new Label("Student ID:"), 0, 1);
        form.add(studentIdField, 1, 1);
        form.add(seatsLabel, 1, 2);
        form.add(new Label("Mode:"), 0, 3);
        form.add(withoutSyncRadio, 1, 3);
        form.add(withSyncRadio, 1, 4);

        VBox root = new VBox(15, new Label("Registration Desk: " + deskName),
                form, registerButton);
        root.setPadding(new Insets(25)); 

        stage.setTitle(deskName); 
        stage.setScene(new Scene(root, 450, 380)); 
    }

    public void setCourses(List<Course> courses) {
        courseComboBox.getItems().setAll(courses);
    }

    public Stage getStage() {
        return stage;
    }

    public ComboBox<Course> getCourseComboBox() {
        return courseComboBox;
    }

    public TextField getStudentIdField() {
        return studentIdField;
    }

    public Label getSeatsLabel() {
        return seatsLabel;
    }

    public RadioButton getWithSyncRadio() {
        return withSyncRadio;
    }

    public Button getRegisterButton() { 
        return registerButton;
    }
}
