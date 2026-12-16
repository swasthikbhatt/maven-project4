package org.example;

import org.example.config.AppConfig;
import org.example.entity.Student;
import org.example.repository.StudentRepository;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringJdbc
{
    public static void main(String[] args)
    {
        // Create Spring Container
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class))
        {
            // Get StudentRepository Bean
            StudentRepository repository = context.getBean(StudentRepository.class);

            // TRUNCATE - Uncomment only when you want to delete ALL records.
            repository.truncateStudents();

            // CREATE
            System.out.println("\n--- CREATE ---");

            Student student1 = new Student(null, "Swasthik", "swasthik1@gmail.com", 23);
            int insertedRows = repository.createStudent(student1);
            System.out.println("Rows inserted: " + insertedRows);

            // READ BY ID
            System.out.println("\n--- READ BY ID ---");
            Student student = repository.getStudentById(1L);
            System.out.println(student);

            // READ ALL
            System.out.println("\n--- READ ALL ---");
            repository.getAllStudents().forEach(System.out::println);

            // UPDATE
            System.out.println("\n--- UPDATE ---");
            Student updatedStudent = new Student(1L, "Swasthik Updated", "swasthik1@gmail.com", 24);
            int updatedRows = repository.updateStudent(updatedStudent);
            System.out.println("Rows updated: " + updatedRows);

            // DELETE
            System.out.println("\n--- DELETE ---");
            int deletedRows = repository.deleteStudent(1L);
            System.out.println("Rows deleted: " + deletedRows);


            // VERIFY
            System.out.println("\n--- FINAL STUDENT LIST ---");
            repository.getAllStudents().forEach(System.out::println);
        }
    }
}