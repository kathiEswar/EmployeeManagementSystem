
package com.employee.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchEmployee {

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

                String query = "SELECT * FROM employees WHERE emp_id = ?";

                try (PreparedStatement ps = con.prepareStatement(query)) {

                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {

                            System.out.println("\nEmployee Found!");

                            System.out.println("ID         : " + rs.getInt("emp_id"));
                            System.out.println("Name       : " + rs.getString("emp_name"));
                            System.out.println("Email      : " + rs.getString("email"));
                            System.out.println("Department : " + rs.getString("department"));
                            System.out.println("Salary     : " + rs.getDouble("salary"));

                        } else {

                            System.out.println("Employee Not Found!");
                        }
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
