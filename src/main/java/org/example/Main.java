package org.example;

import java.sql.*;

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

    // CREATE - Insert Student
    public static int createStudent(String name, String email, int age) throws SQLException
    {
        // returning id is a PostgreSQL feature that allows you to retrieve the generated ID immediately after inserting a record.
        String sql = """
                insert into students (name, email, age)
                values (?, ?, ?)
                returning id
                """;

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    int id = rs.getInt("id");
                    System.out.println("Student inserted successfully. ID: " + id);
                    return id;
                }
            }
        }
        throw new SQLException("Student insertion failed");
    }

    // READ - Get Student By ID
    public static void getStudentById(int id) throws SQLException {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Age: " + rs.getInt("age"));

                }
                else
                {
                    System.out.println("Student not found");
                }
            }
        }
    }
}