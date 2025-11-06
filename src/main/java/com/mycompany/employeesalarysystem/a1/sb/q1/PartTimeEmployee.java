/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeesalarysystem.a1.sb.q1;


public class PartTimeEmployee extends Employee {
    
    //Part time employees might get paid hourly (rate x hours worked)
    public PartTimeEmployee(String id, String name, double salary) {
        
        super(id, name, salary);
    }

@Override
public void displayInfo() {
System.out.println("Employee Type: Part Time");
        
    super.displayInfo();
  }
}
