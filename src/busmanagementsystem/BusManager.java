/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busmanagementsystem;


import java.sql.*;

public class BusManager {
    
    public static void addNewBus() {
        System.out.println("\n--- ADD NEW BUS ---");
        
        String busNumber = Main.getStringInput("Enter Bus Number: ");
        int capacity = Main.getIntInput("Enter Capacity: ");
        String route = Main.getStringInput("Enter Route: ");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO bus (bus_number, capacity, route) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, busNumber);
            pstmt.setInt(2, capacity);
            pstmt.setString(3, route);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Bus added successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding bus: " + e.getMessage());
        }
    }
    
    public static void viewAllBuses() {
        System.out.println("\n--- ALL BUSES ---");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM bus WHERE is_active = TRUE";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            System.out.printf("%-5s %-10s %-10s %-30s\n", "ID", "Bus No.", "Capacity", "Route");
            System.out.println("------------------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-5d %-10s %-10d %-30s\n",
                    rs.getInt("bus_id"),
                    rs.getString("bus_number"),
                    rs.getInt("capacity"),
                    rs.getString("route"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing buses: " + e.getMessage());
        }
    }
    
    public static boolean isValidBusId(int busId) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT bus_id FROM bus WHERE bus_id = ? AND is_active = TRUE";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, busId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }
}