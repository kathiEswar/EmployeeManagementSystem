
package com.employee.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewEmployees {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            String query = "SELECT * FROM employees";

            try (con;
                 PreparedStatement ps = con.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("EMPLOYEE DETAILS");
                System.out.println("----------------------------------------------");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Employee ID : " + rs.getInt("emp_id"));
                    System.out.println("Name        : " + rs.getString("emp_name"));
                    System.out.println("Email       : " + rs.getString("email"));
                    System.out.println("Department  : " + rs.getString("department"));
                    System.out.println("Salary      : " + rs.getDouble("salary"));

                    System.out.println("----------------------------------------------");
                }

                if (!found) {
                    System.out.println("No Employees Found!");
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
