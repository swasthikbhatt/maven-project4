package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import javax.sql.DataSource;

/*
    In Raw JDBC, you created the connection manually using:
    DriverManager.getConnection(URL, USERNAME, PASSWORD);
    In Spring JDBC, we'll configure a DataSource and JdbcTemplate.
 */
@Configuration
public class AppConfig
{
    // HikariDataSource implements DataSource, means DataSource is a interface when we create object we get HikariDataSource object i.e ConnectionPool.
    // JDBCTemplate use DataSource to get the connections.
    // Configure Database Connection
    @Bean
    public DataSource dataSource()
    {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5433/maven-project4");
        dataSource.setUsername("postgres");
        dataSource.setPassword("Puttu@123");
        return dataSource;
    }

    // Configure JdbcTemplate
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource)
    {
        return new JdbcTemplate(dataSource);
    }
}