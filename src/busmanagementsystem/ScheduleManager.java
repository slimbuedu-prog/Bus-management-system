/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busmanagementsystem;

import java.sql.*;

public class ScheduleManager {
    
    public static void createSchedule() {
        System.out.println("\n--- CREATE SCHEDULE ---");
        
        BusManager.viewAllBuses();
        int busId = Main.getIntInput("\nSelect Bus ID: ");
        
        if (!BusManager.isValidBusId(busId)) {
            System.out.println("Invalid Bus ID!");
            return;
        }
        
        DriverManager.viewAllDrivers();
        int driverId = Main.getIntInput("\nSelect Driver ID: ");
        
        if (!DriverManager.isValidDriverId(driverId)) {
            System.out.println("Invalid Driver ID!");
            return;
        }
        
        String source = Main.getStringInput("Enter Source: ");
        String destination = Main.getStringInput("Enter Destination: ");
        String departure = Main.getStringInput("Enter Departure Time (HH:MM): ");
        String arrival = Main.getStringInput("Enter Arrival Time (HH:MM): ");
        String date = Main.getStringInput("Enter Schedule Date (YYYY-MM-DD): ");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO schedule (bus_id, driver_id, source, destination, " +
                         "departure_time, arrival_time, schedule_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, busId);
            pstmt.setInt(2, driverId);
            pstmt.setString(3, source);
            pstmt.setString(4, destination);
            pstmt.setString(5, departure);
            pstmt.setString(6, arrival);
            pstmt.setString(7, date);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Schedule created successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error creating schedule: " + e.getMessage());
        }
    }
    
    public static void viewTodaySchedules() {
        System.out.println("\n--- TODAY'S SCHEDULES ---");
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT s.schedule_id, b.bus_number, d.name as driver_name, " +
                         "s.source, s.destination, s.departure_time, s.arrival_time " +
                         "FROM schedule s " +
                         "JOIN bus b ON s.bus_id = b.bus_id " +
                         "JOIN driver d ON s.driver_id = d.driver_id " +
                         "WHERE s.schedule_date = CURDATE() " +
                         "ORDER BY s.departure_time";
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            System.out.printf("%-5s %-10s %-20s %-15s %-15s %-10s %-10s\n",
                "ID", "Bus", "Driver", "Source", "Destination", "Departure", "Arrival");
            System.out.println("--------------------------------------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-5d %-10s %-20s %-15s %-15s %-10s %-10s\n",
                    rs.getInt("schedule_id"),
                    rs.getString("bus_number"),
                    rs.getString("driver_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getTime("departure_time"),
                    rs.getTime("arrival_time"));
            }
        } catch (SQLException e) {
            System.out.println("Error viewing schedules: " + e.getMessage());
        }
    }
}