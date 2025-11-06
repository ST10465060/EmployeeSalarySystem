/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeesalarysystem.a1.sb.q1;


public class EmployeeSalarySystemA1SBQ1 {

public static void main(String[] args) {
        
//Array of employees
Employee[] employees = new Employee[3];

    //Add some employees (inheritance in action)
    employees[0] = new FullTimeEmployee("001", "Jonel", 25000);
    employees[1] = new PartTimeEmployee("002", "Thys", 12000);
    employees[2] = new FullTimeEmployee("003", "Eddie", 30000);

        //Print salary report
        System.out.println("EMPLOYEE SALARY REPORT");
        System.out.println("======================");
        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println("----------------------");
        }
    }
}
