/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeesalarysystem.a1.sb.q1;

public class Employee {
    
    //Workforce/Employee information
    private String id;
    private String name;
    private double salary;
    
    //constructor
    public Employee(String id, String name, double salary) {
    this.id = id;
    this.name = name;
    this.salary = salary;
    
  }
    //Getters and setters (information)
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
        
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    //Display employee details
    public void displayInfo() {
        
        System.out.println("ID: " + id);
        System.out.println("NAME: " + name);
        System.out.println("SALARY: " + salary);
    }
}
