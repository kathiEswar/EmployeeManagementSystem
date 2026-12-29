
package com.employee.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            try (con) {

                System.out.print("Enter Employee ID to Delete: ");
                int id = sc.nextInt();

                String query = "DELETE FROM employees WHERE emp_id = ?";

                try (PreparedStatement ps = con.prepareStatement(query)) {

                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Employee Deleted Successfully!");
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

