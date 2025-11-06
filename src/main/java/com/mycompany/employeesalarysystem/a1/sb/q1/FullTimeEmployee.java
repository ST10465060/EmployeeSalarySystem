/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeesalarysystem.a1.sb.q1;


public class FullTimeEmployee extends Employee {
    
    //full time employees get a fixed monthly salary
    public FullTimeEmployee(String id, String name, double salary) {
        
    //Call parent constructor
    super(id, name, salary);
    }

//overide display information to indicate employee type
@Override
public void displayInfo(){
System.out.println("Employee Type: Full Time");

super.displayInfo();

  }
    
}
