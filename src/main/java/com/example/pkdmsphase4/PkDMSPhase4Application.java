package com.example.pkdmsphase4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * Entry point for the PkDMS Phase 4 Spring Boot application.
 * <p>
 * This class prompts the user for MySQL database credentials at runtime,
 * dynamically configures the Spring DataSource properties, validates the
 * database connection, and then launches the Spring Boot application.
 * <p>
 * The application uses command-line input instead of hardcoded configuration
 * to support flexible database setup during development or testing.
 */
@SpringBootApplication
public class PkDMSPhase4Application {

    /**
     * Main method that initializes the application. It performs the following steps:
     * <ol>
     *     <li>Prompts the user for MySQL database name, username, and password.</li>
     *     <li>Constructs a JDBC URL and sets Spring DataSource properties dynamically.</li>
     *     <li>Tests the database connection before launching the Spring Boot context.</li>
     *     <li>Starts the PkDMS Phase 4 application if the connection is successful.</li>
     * </ol>
     *
     * @param args standard command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask user for database details
        System.out.print("Enter MySQL database name (ex: pokemondb): ");
        String dbName = scanner.nextLine().trim();

        System.out.print("Enter MySQL username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter MySQL password: ");
        String password = scanner.nextLine().trim();

        // Build JDBC URL
        String jdbcUrl = "jdbc:mysql://localhost:3306/" + dbName
                + "?useSSL=false&allowPublicKeyRetrieval=true&requireSSL=false&serverTimezone=UTC";

        // Set Spring datasource properties dynamically
        System.setProperty("spring.datasource.url", jdbcUrl);
        System.setProperty("spring.datasource.username", username);
        System.setProperty("spring.datasource.password", password);

        // Test connection before launching the Spring Boot app
        System.out.println("\nTesting database connection...");
        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password)) {
            if (conn != null) {
                System.out.println("Connected successfully to database: " + dbName);
            }
        } catch (SQLException e) {
            System.err.println("Failed to connect to database. Please check credentials and try again.");
            System.err.println("Error: " + e.getMessage());
            return; // Stop execution if connection fails
        }

        // Launch the Spring Boot application
        System.out.println("\nStarting PkDMS Phase 4 application...\n");
        SpringApplication.run(PkDMSPhase4Application.class, args);
    }
}
