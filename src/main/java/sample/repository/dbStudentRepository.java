package sample.repository;
import sample.database.DBConnection;

import sample.model.Student;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class dbStudentRepository implements Repository<Student> {

    @Override
    public void add(Student student) {
        String sql="INSERT INTO Students(studentId, studentName, studentEmail, studentPhone, studentDepartment, academicYear)VALUES (?, ?, ?, ?, ?, ?)";

        try  (Connection connection = DBConnection.getConnection();
               PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1, student.getStudentId());
                statement.setString(2, student.getStudentName());
                statement.setString(3, student.getStudentEmail());
                statement.setString(4, student.getStudentPhone());
                statement.setString(5, student.getStudentDepartment());
                statement.setInt(6, student.getAcademicYear());
                int rowsAffected = statement.executeUpdate();
                if (rowsAffected < 0) {
                    throw new IllegalArgumentException(
                            "Student with ID " + student.getStudentId() + " already exists."
                    );
                }

             }

         catch (SQLException e) {
            throw new RuntimeException("Error adding student", e);
        }
    }


    @Override
    public void update(Student item, Student newItem) {
          
        String sql="UPDATE Students SET studentName=?,studentEmail=?,studentPhone=?, studentDepartment=?, academicYear=? WHERE studentId=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, newItem.getStudentName());
            statement.setString(2, newItem.getStudentEmail());
            statement.setString(3, newItem.getStudentPhone());
            statement.setString(4, newItem.getStudentDepartment());
            statement.setInt(5, newItem.getAcademicYear());
            statement.setString(6, item.getStudentId());
             int x=statement.executeUpdate();
            if (x<0) {
                throw new IllegalArgumentException(
                        "Student with ID " + item.getStudentId() + " not found."
                );
            }


        } catch (SQLException e) {
            throw new RuntimeException("Error updating student", e);
        }

    }

    @Override
    public void delete(Student student) {
        String sql="DELETE FROM Students WHERE studentId=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getStudentId());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected < 0) {
                throw new IllegalArgumentException(
                        "Student with ID " + student.getStudentId() + " not found."
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting student", e);
        }
    }

    @Override
    public ObservableList<Student> findAll() {
        String sql="SELECT * FROM Students";
        ObservableList<Student> students = FXCollections.observableArrayList();
        try(Connection connection =DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            var resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Student student = new Student(
                        resultSet.getString("studentId"),
                        resultSet.getString("studentName"),
                        resultSet.getString("studentEmail"),
                        resultSet.getString("studentPhone"),
                        resultSet.getString("studentDepartment"),
                        resultSet.getInt("academicYear")
                );
                students.add(student);
            }
          

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving students", e);
        }
          return students;

    }
}