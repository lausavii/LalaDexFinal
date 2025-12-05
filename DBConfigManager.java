package com.example.pkdmsfinal;

import java.util.Properties;

public class DBConfigManager {

    private static String server;
    private static String username;
    private static String password;

    // --- Getters and Setters ---
    public static String getServer() {
        return server;
    }

    public static void setServer(String server) {
        DBConfigManager.server = server;
    }

    public static String getUsername() {
        return username;
    }

    public static void setUsername(String username) {
        DBConfigManager.username = username;
    }

    public static String getPassword() {
        return password;
    }

    public static void setPassword(String password) {
        DBConfigManager.password = password;
    }

    // --- Build JDBC URL dynamically ---
    public static String getJdbcUrl() {
        return "jdbc:mysql://" + server + ":3306/pokemondb"
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }

    // --- Properties for connection ---
    public static Properties getDBProperties() {
        Properties props = new Properties();
        props.setProperty("user", username);
        props.setProperty("password", password);
        return props;
    }
}
