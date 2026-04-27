package br.edu.ifpr.exemplo_ifpr.dao;

import br.edu.ifpr.exemplo_ifpr.model.Student;
import jakarta.persistence.Query;

import java.util.List;


public class StudentDAO extends DAO<Student>{

    public Student findStudent (int id){
        Student student;
        try{
            student = em.find(Student.class, id);
            return student;
        }catch (Exception e){
            return null;
        }
    }

    public List<Student> findByName(String name){
        List<Student> students;
        try{
            Query query = em.createQuery("SELECT s FROM Student s " +
                    "WHERE s.firstName like :name", Student.class);
            query.setParameter("name", "%"+name+"%");
            students = query.getResultList();
            return students;
        }catch (Exception e){
            return null;
        }
    }

    public List<Student> findAll(){
        List<Student> students;
        try{
            students = em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
            return students;
        }catch (Exception e){
            return null;
        }
    }

}
