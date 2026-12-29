


package com.employee.management;

import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                	AddEmployee.main(args);
                    break;

                case 2:
                    ViewEmployees.main(args);
                    break;

                case 3:
                	 SearchEmployee.main(args);
                    break;

                case 4:
                	UpdateEmployee.main(args);
                    break;

                case 5:
                    DeleteEmployee.main(args);
                    break;

                case 6:
                    System.out.println("Thank You! Application Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

    }
}
