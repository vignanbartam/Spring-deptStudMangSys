package Entity;

import javax.persistence.*;
@Cacheable
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Student() {}

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

  

    public int getId() {
    	return id; 
    	}

    public String getName() { 
    	return name;
    	}

    public String getEmail() { 
    	return email;
    	}

    public void setEmail(String email) {
    	this.email = email;
    	}

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Department getDepartment() {
        return department;
    }
}
