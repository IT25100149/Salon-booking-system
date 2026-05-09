package com.example.demo.entity;

public class Employee extends Person {

    private long id;

    //default constructor
    public Employee() {}

    //parameterized constructor
    public Employee(String name, String email) {
        super(name, email);
    }

    @Override
    public void displayRole() {
    System.out.println("I am an employee");
}

    // Getters and Setters
    public Long getId() {
        return id;
    }
     public void setId(Long id) {
        this.id = id;
    }

}
