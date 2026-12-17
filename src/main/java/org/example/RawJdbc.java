package org.example;

import java.sql.*;

public class RawJdbc
{
    // PostgreSQL Database Configuration
    private static final String URL = "jdbc:postgresql://localhost:5433/maven-project4";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "Puttu@123";

    // Establish Database Connection, DriverManager interact with drivers, in our case Postgres driver.
    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void main(String[] args)
    {
        try
        {
            truncateStudents();
            int id1 = createStudent("swasthik", "swasthikbhatt18@gmail.com", 23);
            int id2 = createStudent("swathi", "swathi@gmail.com", 28);

            // READ BY ID
            System.out.println("\n--- READ BY ID ---");
            getStudentById(id1);

            // READ ALL
            System.out.println("\n--- READ ALL ---");
            getAllStudents();

            // UPDATE
            System.out.println("\n--- UPDATE ---");
            updateStudent(id1, "Swasthik Suresh Bhat", "swasthikbhatt@gmail.com", 18);

            // DELETE
            System.out.println("\n--- DELETE ---");
            deleteStudent(id2);

            // VERIFY
            System.out.println("\n--- FINAL STUDENT LIST ---");
            getAllStudents();
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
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

        // PreparedStatement wraps the sql string into a query, PreparedStatement takes an SQL string and creates a prepared SQL statement that can be executed against the database.
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            // These are parameter-binding methods of PreparedStatement. They replace the ? placeholders in your SQL query with actual values.
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);

            /* Typically, executeQuery() is used for SELECT statements. Used for SQL statements that return a ResultSet.
               executeUpdate() Used for INSERT, UPDATE and DELETE statements that return an affected-row count.
               here 1 row will be returned.
                ┌────┐
                │ id │
                ├────┤
                │  2 │
                └────┘
            */
            try (ResultSet rs = ps.executeQuery()) //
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
    public static void getStudentById(int id) throws SQLException
    {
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

    // READ - Get All Students
    public static void getAllStudents() throws SQLException
    {
        String sql = "SELECT * FROM students";

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    System.out.println("ID: " + rs.getLong("id") + " | Name: " + rs.getString("name") + " | Email: " + rs.getString("email") + " | Age: " + rs.getInt("age"));
                }
            }
        }
    }

    // UPDATE - Update Student
    public static void updateStudent(long id, String name, String email, int age) throws SQLException
    {
        String sql = """
            UPDATE students
            SET name = ?, email = ?, age = ?
            WHERE id = ?
            """;

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setLong(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Student updated successfully");
            else System.out.println("Student not found");
        }
    }

    // DELETE - Delete Student
    public static void deleteStudent(long id) throws SQLException
    {
        String sql = "delete from students where id = ?";

        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setLong(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) System.out.println("Student deleted successfully");
            else System.out.println("Student not found");
        }
    }

    // TRUNCATE - Delete All Students
    public static void truncateStudents() throws SQLException
    {
        String sql = "truncate table students restart identity";

        // truncate is not a row-counting command in PostgreSQL. executeUpdate() returns the number of affected rows for INSERT, UPDATE and DELETE, but for statements that don't report a row count (like TRUNCATE or CREATE TABLE) the JDBC driver returns 0.
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql))
        {
            int count = ps.executeUpdate();
            System.out.println("All " + count + " rows/students deleted successfully");
        }
    }
}