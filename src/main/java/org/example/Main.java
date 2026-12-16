package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main
{
    // PostgreSQL Database Configuration
    private static final String URL = "jdbc:postgresql://localhost:5433/maven-project4";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "Puttu@123";

    // Establish Database Connection, DriverManager interact with drivers, in our case postgres driver.
    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void main(String[] args)
    {
    }
}