package br.edu.ifpr.exemplo_ifpr.service;

import br.edu.ifpr.exemplo_ifpr.dao.StudentDAO;
import br.edu.ifpr.exemplo_ifpr.model.Student;

import java.util.List;

public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();

    public void save(Student student) {
        studentDAO.getInstance().persist(student);
    }

    public List<Student> findByName(String name) {
        List<Student> students = studentDAO.findByName(name);
        return students;
    }

    public List<Student> findAll() {
        return studentDAO.findAll();
    }

}
