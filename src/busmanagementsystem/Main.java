/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package busmanagementsystem;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== BUS MANAGEMENT SYSTEM ===");
        
        // Initialize database connection
        DatabaseConnection.initialize();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("Choose option: ");
            
            switch (choice) {
                case 1:
                    BusManager.addNewBus();  // This will work!
                    break;
                case 2:
                    BusManager.viewAllBuses();  // This will work!
                    break;
                case 3:
                    DriverManager.addNewDriver();  // This will work!
                    break;
                case 4:
                    DriverManager.viewAllDrivers();  // This will work!
                    break;
                case 5:
                    ScheduleManager.createSchedule();  // This will work!
                    break;
                case 6:
                    ScheduleManager.viewTodaySchedules();  // This will work!
                    break;
                case 7:
                    System.out.println("Exiting system. Goodbye!");
                    DatabaseConnection.close();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            // Pause before showing menu again
            if (running && choice >= 1 && choice <= 6) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    
    private static void showMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Add New Bus");
        System.out.println("2. View All Buses");
        System.out.println("3. Add New Driver");
        System.out.println("4. View All Drivers");
        System.out.println("5. Create Schedule");
        System.out.println("6. View Today's Schedules");
        System.out.println("7. Exit");
    }
    
    public static int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }
    
    public static String getStringInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
}