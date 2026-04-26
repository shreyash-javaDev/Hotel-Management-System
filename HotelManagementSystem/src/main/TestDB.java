package main;

import java.sql.Connection;
import dao.DBUtil;

public class TestDB {
    public static void main(String[] args) {
        try (Connection conn = DBUtil.getConnection()) {
            if (conn != null) {
                System.out.println(" Connection established successfully!");
            } else {
                System.out.println(" Failed to make connection!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
