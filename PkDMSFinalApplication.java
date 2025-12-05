package com.example.pkdmsfinal;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PkDMSFinalApplication {

    private static boolean connected = false;

    public static void main(String[] args) {
        if (!connected) {
            promptDatabaseCredentials();
            testDatabaseConnection();
            connected = true;
        }

        SpringApplication.run(PkDMSFinalApplication.class, args);
    }

    private static void promptDatabaseCredentials() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter MySQL server address (ex: localhost): ");
        DBConfigManager.setServer(scanner.nextLine());

        System.out.print("Enter MySQL username: ");
        DBConfigManager.setUsername(scanner.nextLine());

        System.out.print("Enter MySQL password: ");
        DBConfigManager.setPassword(scanner.nextLine());

    }

    private static void testDatabaseConnection() {
        try (Connection connection = DriverManager.getConnection(
                DBConfigManager.getJdbcUrl(),
                DBConfigManager.getDBProperties()
        )) {
            System.out.println("Connection successful!");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            System.exit(1); // Stop app if connection fails
        }
    }

    // Create a DataSource bean dynamically for Spring Boot
    @Bean
    public HikariDataSource dataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(DBConfigManager.getJdbcUrl());
        ds.setUsername(DBConfigManager.getUsername());
        ds.setPassword(DBConfigManager.getPassword());
        ds.setMaximumPoolSize(10);
        ds.setPoolName("PkDMSHikariPool");
        return ds;
    }
}
