package dao;


import org.springframework.stereotype.Component;

import Entity.Student;

import javax.persistence.*;

@Component
public class StudentDAO {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("post");

    // CREATE
    public void save(Student student) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(student);
        em.getTransaction().commit();
        em.close();
    }

    // READ
    public Student findById(int id) {
        EntityManager em = emf.createEntityManager();
        Student student = em.find(Student.class, id);
        em.close();
        return student;
    }

    // UPDATE
    public void update(int id, String newEmail) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student student = em.find(Student.class, id);
        if (student != null) {
            student.setEmail(newEmail);
        }
        em.getTransaction().commit();
        em.close();
    }

    // DELETE
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);
        }
        em.getTransaction().commit();
        em.close();
    }
}