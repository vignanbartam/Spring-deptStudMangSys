package Entity;

import javax.persistence.*;
import java.util.*;
@Cacheable
@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToMany(mappedBy = "department",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Student> students = new ArrayList<>();

    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    // Bidirectional Sync
    public void addStudent(Student student) {
        students.add(student);
        student.setDepartment(this);
    }



    public int getId() { 
    	return id; 
    }

    public String getName() {
    	return name; 
    }

    public void setName(String name) { 
    	this.name = name; 
    }

    public List<Student> getStudents() {
    	return students; 
    	}
}