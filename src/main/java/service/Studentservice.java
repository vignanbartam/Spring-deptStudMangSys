package service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import Entity.Student;
import dao.StudentDAO;

@Component
public class Studentservice {

    @Autowired
    private StudentDAO studentDAO;

    public void createStudent(Student student) {
        studentDAO.save(student);
    }

    public Student getStudent(int id) {
        return studentDAO.findById(id);
    }

    public void updateStudent(int id, String email) {
        studentDAO.update(id, email);
    }

    public void deleteStudent(int id) {
        studentDAO.delete(id);
    }
}