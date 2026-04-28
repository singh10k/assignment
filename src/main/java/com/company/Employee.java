package com.company;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    public int id;
    public String firstName;
    public String lastName;
    public double salary;
    public Integer managerId;

    public List<Employee> subordinates = new ArrayList<>();

    public String getFullName() {
        return firstName + " " + lastName;
    }
}