
package com.employee.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

public class AddEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            try (con) {

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                if (name.trim().length() < 3) {
                    System.out.println("Invalid Name! Enter At Least 3 Characters.");
                    return;
                }

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    System.out.println("Invalid Email Format!");
                    return;
                }

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                if (salary <= 0) {
                    System.out.println("Invalid Salary! Salary Must Be Greater Than Zero.");
                    return;
                }

                String query = "INSERT INTO employees (emp_name, email, department, salary) VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(query)) {

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, department);
                    ps.setDouble(4, salary);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Employee Added Successfully!");
                    }
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("Email Already Exists! Please Use Another Email.");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
