package br.edu.ifpr.exemplo_ifpr.controller;


import br.edu.ifpr.exemplo_ifpr.dao.StudentDAO;
import br.edu.ifpr.exemplo_ifpr.model.Student;
import br.edu.ifpr.exemplo_ifpr.service.StudentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class StudentController {

    @FXML
    private TextField firstName;

    @FXML
    private TextField middleName;

    @FXML
    private TextField lastName;

    @FXML
    private TextField findStudent;

    @FXML
    private TableView<Student> table;
    @FXML
    private TableColumn<Student, Integer> idColumn;
    @FXML
    private TableColumn<Student, String> firstNameColumn;
    @FXML
    private TableColumn<Student, String> middleNameColumn;
    @FXML
    private TableColumn<Student, String> lastNameColumn;

    private StudentService studentService = new StudentService();
    private List<Student> students;

    @FXML
    public void initialize() {
        students = new ArrayList<>();
        findAllStudent();
        initializateTableColumns();
        updateTable();
    }

    @FXML
    protected void saveStudent() {
        Student student = Student.builder()
                .firstName(firstName.getText())
                .middleName(middleName.getText())
                .lastName(lastName.getText())
                .build();

        studentService.save(student);

        firstName.clear();
        middleName.clear();
        lastName.clear();
    }

    @FXML
    protected void findStudentByName(){

        students = studentService.findByName(findStudent.getText());
        for(Student student : students){
            System.out.println(student.getFirstName());
        }
        updateTable();
    }

    private void updateTable() {
        table.setItems(FXCollections.observableArrayList(students));
    }

    private void initializateTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        middleNameColumn.setCellValueFactory(new PropertyValueFactory<>("middleName"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
    }

    private void findAllStudent(){
        students = studentService.findAll();
    }

}
