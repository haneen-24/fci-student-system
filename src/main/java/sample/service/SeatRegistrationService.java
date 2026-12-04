package sample.service;

import sample.model.Course;
import sample.model.Enrollment;
import sample.repository.Repository;
import sample.validation.Validator;

public class SeatRegistrationService {

    private static final long DELAY_MS = 3000;

    private final Repository<Enrollment> enrollmentRepository;
    private final Repository<Course> courseRepository;
    private final Validator<Enrollment> validator;

    public SeatRegistrationService(
            Repository<Enrollment> enrollmentRepository,
            Repository<Course> courseRepository,
            Validator<Enrollment> validator) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.validator = validator;
    }

    public String register(int studentId, String courseCode, boolean useSync) {
        if (useSync) {
            return registerSynchronized(studentId, courseCode);
        }
        return doRegister(studentId, courseCode);
    }

    private synchronized String registerSynchronized(int studentId, String courseCode) {
        return doRegister(studentId, courseCode);
    }

    public int seatsTaken(String courseCode) {
        int count = 0;
        for (Enrollment e : enrollmentRepository.findAll()) {
            if (e.getCourseCode().equalsIgnoreCase(courseCode)) {
                count++;
            }
        }
        return count;
    }

    private String doRegister(int studentId, String courseCode) {
        Enrollment enrollment = new Enrollment(studentId, courseCode);

        String error = validator.validate(enrollment);
        if (error != null) {
            return error;
        }

        Course course = findCourse(courseCode);
        if (course == null) {
            return "Course not found.";
        }

        for (Enrollment e : enrollmentRepository.findAll()) {
            if (e.getStudentId() == studentId
                    && e.getCourseCode().equalsIgnoreCase(courseCode)) {
                return "Student is already enrolled in this course.";
            }
        }

        if (seatsTaken(courseCode) >= course.getCapacity()) {
            return "Course is full.";
        }

        try {
            Thread.sleep(DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Registration was interrupted.";
        }

        enrollmentRepository.add(enrollment);
        return null;
    }

    private Course findCourse(String courseCode) {
        for (Course c : courseRepository.findAll()) {
            if (c.getCode().equalsIgnoreCase(courseCode)) {
                return c;
            }
        }
        return null;
    }
}