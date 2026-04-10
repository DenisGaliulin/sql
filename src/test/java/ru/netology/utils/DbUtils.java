package ru.netology.utils;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtils {
    private static final String URL = "jdbc:mysql://localhost:3306/app?useSSL=false&serverTimezone=UTC";
    private static final String USER = "app";
    private static final String PASSWORD = "pass";

    public static String getVerificationCode() {
        String sql = "SELECT code FROM auth_codes ORDER BY created DESC LIMIT 1";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            QueryRunner runner = new QueryRunner();
            return runner.query(conn, sql, new ScalarHandler<>());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void clearData() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            QueryRunner runner = new QueryRunner();
            runner.update(conn, "DELETE FROM card_transactions");
            runner.update(conn, "DELETE FROM auth_codes");
            runner.update(conn, "DELETE FROM cards");
            runner.update(conn, "DELETE FROM users");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}