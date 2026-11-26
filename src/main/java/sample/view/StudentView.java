package sample.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import sample.model.Student;

public class StudentView {

    private final VBox root;

    private TextField searchField;

    private TableView<Student> studentTable;

    private Button addButton;
    private Button editButton;
    private Button deleteButton;

    public StudentView() {

        root = new VBox(20);

        root.setPadding(new Insets(30));

        Label title = new Label("Students");

        Label description = new Label(
                "Search and manage registered students"
        );

        VBox titleSection = new VBox(5, title, description);

        root.getChildren().addAll(
                titleSection,
                createSearchSection(),
                createStudentTable()
        );

        VBox.setVgrow(studentTable, Priority.ALWAYS);
    }

    private HBox createSearchSection() {

        searchField = new TextField();

        searchField.setPromptText(
                "Search by student name or ID..."
        );

        searchField.setPrefHeight(45);

        addButton = new Button("➕ Add Student");

        editButton = new Button("✏ Edit Student");

        deleteButton = new Button("🗑 Delete Student");

        addButton.setPrefHeight(45);

        editButton.setPrefHeight(45);

        deleteButton.setPrefHeight(45);

        HBox box = new HBox(
                10,
                searchField,
                addButton,
                editButton,
                deleteButton
        );

        box.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow(searchField, Priority.ALWAYS);

        return box;
    }

    private TableView<Student> createStudentTable() {

        studentTable = new TableView<>();

        TableColumn<Student, String> idColumn =
                new TableColumn<>("Student ID");

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentId")
        );

        TableColumn<Student, String> nameColumn =
                new TableColumn<>("Name");

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentName")
        );

        TableColumn<Student, String> emailColumn =
                new TableColumn<>("Email");

        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentEmail")
        );


        TableColumn<Student, String> phoneColumn =
                new TableColumn<>("Phone");

        phoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentPhone")
        );


        TableColumn<Student, String> departmentColumn =
                new TableColumn<>("Department");

        departmentColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentDepartment")
        );


        TableColumn<Student, Integer> yearColumn =
                new TableColumn<>("Academic Year");

        yearColumn.setCellValueFactory(
                new PropertyValueFactory<>("academicYear")
        );

        studentTable.getColumns().addAll(
                idColumn,
                nameColumn,
                emailColumn,
                phoneColumn,
                departmentColumn,
                yearColumn
        );

        studentTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        return studentTable;
    }


    public VBox getRoot() {

        return root;
    }

    public TextField getSearchField() {

        return searchField;
    }


    public TableView<Student> getStudentTable() {

        return studentTable;
    }

    public Button getAddButton() {

        return addButton;
    }

    public Button getEditButton() {

        return editButton;
    }

    public Button getDeleteButton() {

        return deleteButton;
    }
}