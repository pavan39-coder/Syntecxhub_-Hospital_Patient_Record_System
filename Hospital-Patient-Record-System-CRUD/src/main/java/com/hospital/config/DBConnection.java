package com.hospital.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String dbUrl = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/hospitaldb");
        String dbUser = System.getenv().getOrDefault("DB_USER", "root");
        String dbPassword = System.getenv().getOrDefault("DB_PASSWORD", "password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        } catch (SQLException | ClassNotFoundException ex) {
            return createFallbackConnection();
        }
    }

    private static Connection createFallbackConnection() throws Exception {
        Class.forName("org.h2.Driver");
        Connection connection = DriverManager.getConnection("jdbc:h2:file:./hospitaldb;DB_CLOSE_DELAY=-1;MODE=MySQL");
        initializeSchema(connection);
        return connection;
    }

    private static void initializeSchema(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS users (
                        user_id INT PRIMARY KEY AUTO_INCREMENT,
                        username VARCHAR(50) UNIQUE NOT NULL,
                        password VARCHAR(255) NOT NULL,
                        role VARCHAR(20) NOT NULL
                    );

                    CREATE TABLE IF NOT EXISTS patients (
                        patient_id INT PRIMARY KEY AUTO_INCREMENT,
                        name VARCHAR(100),
                        age INT,
                        gender VARCHAR(20),
                        contact VARCHAR(20),
                        address VARCHAR(255),
                        blood_group VARCHAR(10),
                        disease VARCHAR(100),
                        medical_history TEXT
                    );
                    """);
        }
    }
}