package org.hyf;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;


public class Main {

    private static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/library_db";
        String user = "postgres";
        String pass = "postgres";
        return DriverManager.getConnection(url, user, pass);
    }
    public  static void insertData() {

    }

    public static void fetchData() {

    }

    public static void main(String[] args) {
        insertData();
        fetchData();
    }
}
