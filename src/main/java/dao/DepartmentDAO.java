package dao;

import org.springframework.stereotype.Component;

import Entity.Department;

import javax.persistence.*;

@Component
public class DepartmentDAO {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("post");

    // CREATE
    public void save(Department dept) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(dept);
        em.getTransaction().commit();
        em.close();
    }

    // READ
    public Department findById(int id) {
        EntityManager em = emf.createEntityManager();
        Department dept = em.find(Department.class, id);
        em.close();
        return dept;
    }

    // UPDATE
    public void update(int id, String newName) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Department dept = em.find(Department.class, id);
        if (dept != null) {
            dept.setName(newName);
        }
        em.getTransaction().commit();
        em.close();
    }

    // DELETE
    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Department dept = em.find(Department.class, id);
        if (dept != null) {
            em.remove(dept);   // Cascade deletes students
        }
        em.getTransaction().commit();
        em.close();
    }
}