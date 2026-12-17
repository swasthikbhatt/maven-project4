package org.example.repository;

import org.example.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository
{
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public StudentRepository(JdbcTemplate jdbcTemplate)
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    // CREATE
    public int createStudent(Student student)
    {
        String sql = """
                INSERT INTO students (name, email, age)
                VALUES (?, ?, ?)
                """;
        return jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getAge());
    }

    // READ - Get Student By ID
    // queryForObject always returns 1 row.
    public Student getStudentById(long id)
    {
        String sql = "SELECT * FROM students WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new Student(rs.getLong("id"), rs.getString("name"), rs.getString("email"), rs.getInt("age")), id);
    }

    // READ - Get All Students
    public List<Student> getAllStudents()
    {
        String sql = "SELECT * FROM students ORDER BY id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Student(rs.getLong("id"), rs.getString("name"), rs.getString("email"), rs.getInt("age"))
        );
    }

    // UPDATE
    public int updateStudent(Student student)
    {
        String sql = """
                UPDATE students
                SET name = ?, email = ?, age = ?
                WHERE id = ?
                """;
        return jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getAge(), student.getId());
    }

    // DELETE
    public int deleteStudent(long id)
    {
        String sql = "DELETE FROM students WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    // TRUNCATE
    public void truncateStudents()
    {
        String sql = "TRUNCATE TABLE students RESTART IDENTITY";
        jdbcTemplate.execute(sql);
    }
}
