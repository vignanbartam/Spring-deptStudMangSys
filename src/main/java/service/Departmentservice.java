package service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import Entity.Department;
import dao.DepartmentDAO;

@Component
public class Departmentservice {

    @Autowired
    private DepartmentDAO departmentDAO;

    public void createDepartment(Department dept) {
        departmentDAO.save(dept);
    }

    public Department getDepartment(int id) {
        return departmentDAO.findById(id);
    }

    public void updateDepartment(int id, String newName) {
        departmentDAO.update(id, newName);
    }

    public void deleteDepartment(int id) {
        departmentDAO.delete(id);
    }
}