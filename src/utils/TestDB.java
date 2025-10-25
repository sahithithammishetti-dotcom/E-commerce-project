package utils;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection con = Database.getConnection()) {
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
