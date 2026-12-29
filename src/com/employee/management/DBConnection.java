
package com.employee.management;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_db";

    private static final String USERNAME = "root";

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() {

        Connection con = null;

        try {

            if (PASSWORD == null || PASSWORD.isEmpty()) {
                System.out.println("Database Password Not Configured!");
                return null;
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    URL, USERNAME, PASSWORD
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}
