package com.example.pkdmsphase4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.Scanner;

/**
 * Configuration class responsible for creating and configuring the application's
 * database connection.
 * <p>
 * This class prompts the user for MySQL host, port, database name, username, and password
 * at application startup. It then constructs a {@link DataSource} for Spring to use.
 * </p>
 */
@Configuration
public class DatabaseConfig {

    /**
     * Creates and configures the {@link DataSource} bean used by Spring Boot for MySQL access.
     * <p>
     * This method prompts the user in the console for:
     * <ul>
     *     <li>MySQL host</li>
     *     <li>MySQL port (default 3306)</li>
     *     <li>Database name</li>
     *     <li>MySQL username</li>
     *     <li>MySQL password</li>
     * </ul>
     * It then builds a JDBC connection URL and returns a {@link DriverManagerDataSource}.
     * </p>
     *
     * @return a configured {@link DataSource} for connecting to the MySQL database
     */
    @Bean
    public DataSource dataSource() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter MySQL host (e.g., localhost):");
        String host = scanner.nextLine();

        System.out.println("Enter MySQL port (default 3306):");
        String port = scanner.nextLine();
        if (port.isBlank()) port = "3306";

        System.out.println("Enter database name:");
        String dbName = scanner.nextLine();

        System.out.println("Enter MySQL username:");
        String username = scanner.nextLine();

        System.out.println("Enter MySQL password:");
        String password = scanner.nextLine();

        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName + "?useSSL=false&serverTimezone=UTC";

        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        System.out.println("Connecting to database at: " + url);

        return dataSource;
    }
}
