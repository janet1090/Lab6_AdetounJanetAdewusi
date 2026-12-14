package lotto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/lotto_db";

    private static final String USER = "root";

    public static Connection getConnection()
            throws SQLException {

        String password = System.getenv("LOTTO_DB_PASSWORD");

        if (password == null) {
            throw new SQLException(
                    "Database password not configured.");
        }

        return DriverManager.getConnection(
                DB_URL, USER, password);
    }
}