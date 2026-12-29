
package com.employee.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            try (con) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Department: ");
                String department = sc.nextLine();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                if (salary <= 0) {
                    System.out.println("Invalid Salary! Salary Must Be Greater Than Zero.");
                    return;
                }

                String query = "UPDATE employees SET department = ?, salary = ? WHERE emp_id = ?";

                try (PreparedStatement ps = con.prepareStatement(query)) {

                    ps.setString(1, department);
                    ps.setDouble(2, salary);
                    ps.setInt(3, id);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Employee Updated Successfully!");
                    } else {
                        System.out.println("Employee Not Found!");
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
