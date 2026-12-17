package org.example;

import org.example.config.AppConfig;
import org.example.entity.Student;
import org.example.repository.StudentRepository;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/* In Raw JDBC everytime we have to establish the connection and break it.
   Connection establishment with db is a very expensive resource.
   For every 10,000 request we can't do 10,0000 connection.

   So we use connection pool(Just like thread pool) where active connection will be there.
   here we use/borrow the connection from the connection pool,
   Once our application is done we put the connection back to the connection pool.

   Spring boot by defaul use HikariCP connection pool, we can use different connection pool also.
   HikariCP creates the connection pool and keep some active connection.
   We can give how many active connection to keep?
   How much idel time wait for connection.
   More connection means more load to database.

   Whenever we do DataSource.getConnection() will get the connection from this connection pool.
 */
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