package Controller;

import Entity.*;
import service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


@Component
public class UniversityController {

    @Autowired
    private Departmentservice departmentService;

    @Autowired
    private Studentservice studentService;

    public void run() {

//        // CREATE
//        Department cs = new Department("Computer Science");
//
//        Student s1 = new Student("Vignan", "vignan@gmail.com");
//        Student s2 = new Student("Rahul", "rahul@gmail.com");
//
//        cs.addStudent(s1);
//        cs.addStudent(s2);
//
//        departmentService.createDepartment(cs);
//
//        System.out.println("Department and Students Saved");
//
//         
//        Department dept = departmentService.getDepartment(1);
//        System.out.println("Fetched Department: " + dept.getName());
//        
//        
//        departmentService.updateDepartment(1, "CSE");
//        studentService.updateStudent(1, "newvignan@gmail.com");
//
//        System.out.println("Updated Successfully");
    	Department d1 = departmentService.getDepartment(1);
    	Department d2 = departmentService.getDepartment(1);

   
    }


    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(config.AppConfig.class);

        UniversityController controller =
                context.getBean(UniversityController.class);

        controller.run();

        context.close();
    }
}