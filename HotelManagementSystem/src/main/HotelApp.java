package main;

import dao.DBUtil;
import model.Hotel;
import java.sql.*;

public class HotelApp {
    public static void main(String[] args) {
        try (Connection con = DBUtil.getConnection()) {
            System.out.println("Connected to Oracle Database!");

            String query = "SELECT id, name, location FROM hotels";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Hotel hotel = new Hotel(rs.getInt("id"), rs.getString("name"), rs.getString("location"));
                System.out.println(hotel.getId() + " | " + hotel.getName() + " | " + hotel.getLocation());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


// E:\HotelManagementSystem\src\lib\ojdbc11.jar