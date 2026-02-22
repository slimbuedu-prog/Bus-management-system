/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busmanagementsystem;


import java.sql.*;

public class DriverManager {
    
    public static void addNewDriver() {
        System.out.println("\n--- ADD NEW DRIVER ---");
        
        String name = Main.getStringInput("Enter Driver Name: ");
        String license = Main.getStringInput("Enter License Number: ");
        String contact = Main.getStringInput("Enter Contact Number: ");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO driver (name, license_number, contact_number) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, license);
            pstmt.setString(3, contact);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Driver added successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding driver: " + e.getMessage());
        }
    }
    
    public static void viewAllDrivers() {
        System.out.println("\n--- ALL DRIVERS ---");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM driver WHERE is_available = TRUE";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            System.out.printf("%-5s %-20s %-15s %-15s\n", "ID", "Name", "License", "Contact");
            System.out.println("------------------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s %-15s\n",
                    rs.getInt("driver_id"),
                    rs.getString("name"),
                    rs.getString("license_number"),
                    rs.getString("contact_number"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing drivers: " + e.getMessage());
        }
    }
    
    public static boolean isValidDriverId(int driverId) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT driver_id FROM driver WHERE driver_id = ? AND is_available = TRUE";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, driverId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }
}