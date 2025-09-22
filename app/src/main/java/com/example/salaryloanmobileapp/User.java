package com.example.salaryloanmobileapp;

import java.io.Serializable;

public class User implements Serializable {
    // Variables
    private String firstName, lastName, email, password;
    private double monthlySalary;

    // Constructors
    public User(String firstName, String lastName, String email, String password, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.monthlySalary = monthlySalary;
    }

    // Methods
    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public double getMonthlySalary() {
        return this.monthlySalary;
    }
}
