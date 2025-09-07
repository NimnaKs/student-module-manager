package com.example.smm.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton for DB access. Best practice is to manage a pool, but
 * this assignment requires the Singleton pattern explicitly.
 * We expose getConnection() which returns a fresh Connection each call.
 */
public class DB {
    private static DB instance;

    private final String url;
    private final String user;
    private final String pass;

    private DB() {
        String host = System.getenv("DB_HOST") != null ? System.getenv("DB_HOST") : "localhost";
        String port = System.getenv("DB_PORT") != null ? System.getenv("DB_PORT") : "3306";
        String db   = System.getenv("DB_NAME") != null ? System.getenv("DB_NAME") : "smm_db";
        this.user   = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
        this.pass   = System.getenv("DB_PASS") != null ? System.getenv("DB_PASS") : "";

        this.url = "jdbc:mysql://" + host + ":" + port + "/" + db
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found", e);
        }
    }

    public static synchronized DB getInstance() {
        if (instance == null) {
            instance = new DB();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}
