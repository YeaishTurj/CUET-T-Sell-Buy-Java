package com.example.app.database;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/CUET_T_SELL_DB";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private static Properties loadProperties() {
        Properties props = new Properties();
        Path[] candidates = {Path.of("db.properties"), Path.of("App", "db.properties")};
        for (Path path : candidates) {
            if (Files.isRegularFile(path)) {
                try (InputStream in = Files.newInputStream(path)) {
                    props.load(in);
                } catch (IOException e) {
                    System.err.println("Warning: could not read " + path + ": " + e.getMessage());
                }
                break;
            }
        }
        return props;
    }

    private static String resolveSetting(String envKey, Properties props, String propKey, String defaultValue) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isEmpty()) {
            return envVal;
        }
        String propVal = props.getProperty(propKey);
        if (propVal != null && !propVal.isEmpty()) {
            return propVal;
        }
        return defaultValue;
    }

    public static Connection connect() {
        Properties props = loadProperties();
        String url = resolveSetting("DB_URL", props, "db.url", DEFAULT_URL);
        String user = resolveSetting("DB_USER", props, "db.user", DEFAULT_USER);
        String password = resolveSetting("DB_PASSWORD", props, "db.password", DEFAULT_PASSWORD);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            if (connection != null) {
                System.out.println("Connected to the database!");
            } else {
                System.err.println("Database connection failed: DriverManager returned null.");
            }
            return connection;
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}
