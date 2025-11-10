package com.mindproen.mindproen.Entity;

import jakarta.persistence.*;

@Entity
@Table(name ="employees")
public class Employees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employeeid")
    private long id;
    @Column(name = "employeefname")
    private String firstName;
    @Column(name = "employeelname")
    private String lastName;
    @Column(name = "employeedepa")
    private String department;
    @Column(name = "employeesalery")
    private long salary;

    public Employees(String firstName, String lastName, String department, long salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.salary = salary;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }
}
