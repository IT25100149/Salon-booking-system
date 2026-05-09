package com.example.demo.entity;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class Person {

    protected String name;
    protected String email;

    public Person() {
    }

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void displayRole() {
        System.out.println("I am a person");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}