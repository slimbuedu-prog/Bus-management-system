/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busmanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BusManagementGUI extends JFrame {
    private JTabbedPane tabbedPane;
    private JPanel busPanel, driverPanel, schedulePanel;
    
    // Bus Panel Components
    private JTextField txtBusNumber, txtCapacity, txtRoute;
    private JTable busTable;
    private DefaultTableModel busTableModel;
    
    // Driver Panel Components
    private JTextField txtDriverName, txtLicense, txtContact;
    private JTable driverTable;
    private DefaultTableModel driverTableModel;
    
    // Schedule Panel Components
    private JComboBox<String> cmbBus, cmbDriver;
    private JTextField txtSource, txtDestination, txtDeparture, txtArrival, txtDate;
    private JTable scheduleTable;
    private DefaultTableModel scheduleTableModel;
    
    public BusManagementGUI() {
        initComponents();
        setupLayout();
        loadBusData();
        loadDriverData();
        loadTodaySchedules();
        
        // Initialize database connection
        DatabaseConnection.initialize();
    }
    
    private void initComponents() {
        setTitle("Bus Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        
        // Create Tabbed Pane
        tabbedPane = new JTabbedPane();
        
        // Initialize Panels
        busPanel = new JPanel(new BorderLayout());
        driverPanel = new JPanel(new BorderLayout());
        schedulePanel = new JPanel(new BorderLayout());
        
        // Setup each panel
        setupBusPanel();
        setupDriverPanel();
        setupSchedulePanel();
        
        // Add panels to tabbed pane
        tabbedPane.addTab("Bus Management", busPanel);
        tabbedPane.addTab("Driver Management", driverPanel);
        tabbedPane.addTab("Schedule Management", schedulePanel);
        
        add(tabbedPane);
    }
    
    private void setupBusPanel() {
        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Bus"));
        
        inputPanel.add(new JLabel("Bus Number:"));
        txtBusNumber = new JTextField();
        inputPanel.add(txtBusNumber);
        
        inputPanel.add(new JLabel("Capacity:"));
        txtCapacity = new JTextField();
        inputPanel.add(txtCapacity);
        
        inputPanel.add(new JLabel("Route:"));
        txtRoute = new JTextField();
        inputPanel.add(txtRoute);
        
        JButton btnAddBus = new JButton("Add Bus");
        btnAddBus.addActionListener(e -> addNewBus());
        inputPanel.add(btnAddBus);
        
        inputPanel.add(new JLabel(""));
        
        // Table Panel
        String[] busColumns = {"Bus ID", "Bus Number", "Capacity", "Route", "Status"};
        busTableModel = new DefaultTableModel(busColumns, 0);
        busTable = new JTable(busTableModel);
        JScrollPane scrollPane = new JScrollPane(busTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("All Buses"));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnRefreshBus = new JButton("Refresh");
        btnRefreshBus.addActionListener(e -> loadBusData());
        JButton btnDeleteBus = new JButton("Delete Bus");
        btnDeleteBus.addActionListener(e -> deleteBus());
        buttonPanel.add(btnRefreshBus);
        buttonPanel.add(btnDeleteBus);
        
        // Add to bus panel
        busPanel.add(inputPanel, BorderLayout.NORTH);
        busPanel.add(scrollPane, BorderLayout.CENTER);
        busPanel.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupDriverPanel() {
        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Driver"));
        
        inputPanel.add(new JLabel("Driver Name:"));
        txtDriverName = new JTextField();
        inputPanel.add(txtDriverName);
        
        inputPanel.add(new JLabel("License Number:"));
        txtLicense = new JTextField();
        inputPanel.add(txtLicense);
        
        inputPanel.add(new JLabel("Contact Number:"));
        txtContact = new JTextField();
        inputPanel.add(txtContact);
        
        JButton btnAddDriver = new JButton("Add Driver");
        btnAddDriver.addActionListener(e -> addNewDriver());
        inputPanel.add(btnAddDriver);
        
        inputPanel.add(new JLabel(""));
        
        // Table Panel
        String[] driverColumns = {"Driver ID", "Name", "License", "Contact", "Available"};
        driverTableModel = new DefaultTableModel(driverColumns, 0);
        driverTable = new JTable(driverTableModel);
        JScrollPane scrollPane = new JScrollPane(driverTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("All Drivers"));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnRefreshDriver = new JButton("Refresh");
        btnRefreshDriver.addActionListener(e -> loadDriverData());
        JButton btnDeleteDriver = new JButton("Delete Driver");
        btnDeleteDriver.addActionListener(e -> deleteDriver());
        buttonPanel.add(btnRefreshDriver);
        buttonPanel.add(btnDeleteDriver);
        
        // Add to driver panel
        driverPanel.add(inputPanel, BorderLayout.NORTH);
        driverPanel.add(scrollPane, BorderLayout.CENTER);
        driverPanel.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupSchedulePanel() {
        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Create New Schedule"));
        
        inputPanel.add(new JLabel("Select Bus:"));
        cmbBus = new JComboBox<>();
        inputPanel.add(cmbBus);
        
        inputPanel.add(new JLabel("Select Driver:"));
        cmbDriver = new JComboBox<>();
        inputPanel.add(cmbDriver);
        
        inputPanel.add(new JLabel("Source:"));
        txtSource = new JTextField();
        inputPanel.add(txtSource);
        
        inputPanel.add(new JLabel("Destination:"));
        txtDestination = new JTextField();
        inputPanel.add(txtDestination);
        
        inputPanel.add(new JLabel("Departure (HH:MM):"));
        txtDeparture = new JTextField();
        inputPanel.add(txtDeparture);
        
        inputPanel.add(new JLabel("Arrival (HH:MM):"));
        txtArrival = new JTextField();
        inputPanel.add(txtArrival);
        
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        txtDate.setText(java.time.LocalDate.now().toString());
        inputPanel.add(txtDate);
        
        JButton btnCreateSchedule = new JButton("Create Schedule");
        btnCreateSchedule.addActionListener(e -> createSchedule());
        inputPanel.add(btnCreateSchedule);
        
        inputPanel.add(new JLabel(""));
        
        // Table Panel
        String[] scheduleColumns = {"Schedule ID", "Bus", "Driver", "Source", "Destination", 
                                   "Departure", "Arrival", "Date"};
        scheduleTableModel = new DefaultTableModel(scheduleColumns, 0);
        scheduleTable = new JTable(scheduleTableModel);
        JScrollPane scrollPane = new JScrollPane(scheduleTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Today's Schedules"));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnRefreshSchedule = new JButton("Refresh");
        btnRefreshSchedule.addActionListener(e -> {
            loadBusCombo();
            loadDriverCombo();
            loadTodaySchedules();
        });
        JButton btnCancelSchedule = new JButton("Cancel Schedule");
        btnCancelSchedule.addActionListener(e -> cancelSchedule());
        buttonPanel.add(btnRefreshSchedule);
        buttonPanel.add(btnCancelSchedule);
        
        // Add to schedule panel
        schedulePanel.add(inputPanel, BorderLayout.NORTH);
        schedulePanel.add(scrollPane, BorderLayout.CENTER);
        schedulePanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Load combo boxes
        loadBusCombo();
        loadDriverCombo();
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
    }
    
    // ==================== BUS OPERATIONS ====================
    
    private void addNewBus() {
        String busNumber = txtBusNumber.getText().trim();
        String capacityStr = txtCapacity.getText().trim();
        String route = txtRoute.getText().trim();
        
        if (busNumber.isEmpty() || capacityStr.isEmpty() || route.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int capacity = Integer.parseInt(capacityStr);
            
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO bus (bus_number, capacity, route) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, busNumber);
            pstmt.setInt(2, capacity);
            pstmt.setString(3, route);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Bus added successfully!");
                txtBusNumber.setText("");
                txtCapacity.setText("");
                txtRoute.setText("");
                loadBusData();
                loadBusCombo();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding bus: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadBusData() {
        try {
            busTableModel.setRowCount(0);
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM bus WHERE is_active = TRUE ORDER BY bus_id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("bus_id"),
                    rs.getString("bus_number"),
                    rs.getInt("capacity"),
                    rs.getString("route"),
                    rs.getBoolean("is_active") ? "Active" : "Inactive"
                };
                busTableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void deleteBus() {
        int selectedRow = busTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a bus to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int busId = (int) busTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this bus?", 
                                                   "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DatabaseConnection.getConnection();
                String query = "UPDATE bus SET is_active = FALSE WHERE bus_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, busId);
                pstmt.executeUpdate();
                loadBusData();
                loadBusCombo();
                JOptionPane.showMessageDialog(this, "Bus deleted successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // ==================== DRIVER OPERATIONS ====================
    
    private void addNewDriver() {
        String name = txtDriverName.getText().trim();
        String license = txtLicense.getText().trim();
        String contact = txtContact.getText().trim();
        
        if (name.isEmpty() || license.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String query = "INSERT INTO driver (name, license_number, contact_number) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, license);
            pstmt.setString(3, contact);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Driver added successfully!");
                txtDriverName.setText("");
                txtLicense.setText("");
                txtContact.setText("");
                loadDriverData();
                loadDriverCombo();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding driver: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadDriverData() {
        try {
            driverTableModel.setRowCount(0);
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT * FROM driver WHERE is_available = TRUE ORDER BY driver_id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("driver_id"),
                    rs.getString("name"),
                    rs.getString("license_number"),
                    rs.getString("contact_number"),
                    rs.getBoolean("is_available") ? "Available" : "Not Available"
                };
                driverTableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void deleteDriver() {
        int selectedRow = driverTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a driver to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int driverId = (int) driverTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this driver?", 
                                                   "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DatabaseConnection.getConnection();
                String query = "UPDATE driver SET is_available = FALSE WHERE driver_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, driverId);
                pstmt.executeUpdate();
                loadDriverData();
                loadDriverCombo();
                JOptionPane.showMessageDialog(this, "Driver deleted successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // ==================== SCHEDULE OPERATIONS ====================
    
    private void loadBusCombo() {
        try {
            cmbBus.removeAllItems();
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT bus_id, bus_number FROM bus WHERE is_active = TRUE";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                cmbBus.addItem(rs.getInt("bus_id") + " - " + rs.getString("bus_number"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadDriverCombo() {
        try {
            cmbDriver.removeAllItems();
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT driver_id, name FROM driver WHERE is_available = TRUE";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                cmbDriver.addItem(rs.getInt("driver_id") + " - " + rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void createSchedule() {
        if (cmbBus.getSelectedItem() == null || cmbDriver.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select bus and driver!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String busItem = cmbBus.getSelectedItem().toString();
        int busId = Integer.parseInt(busItem.split(" - ")[0]);
        
        String driverItem = cmbDriver.getSelectedItem().toString();
        int driverId = Integer.parseInt(driverItem.split(" - ")[0]);
        
        String source = txtSource.getText().trim();
        String destination = txtDestination.getText().trim();
        String departure = txtDeparture.getText().trim();
        String arrival = txtArrival.getText().trim();
        String date = txtDate.getText().trim();
        
        if (source.isEmpty() || destination.isEmpty() || departure.isEmpty() || 
            arrival.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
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
                JOptionPane.showMessageDialog(this, "Schedule created successfully!");
                txtSource.setText("");
                txtDestination.setText("");
                txtDeparture.setText("");
                txtArrival.setText("");
                loadTodaySchedules();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error creating schedule: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadTodaySchedules() {
        try {
            scheduleTableModel.setRowCount(0);
            Connection conn = DatabaseConnection.getConnection();
            String query = "SELECT s.schedule_id, b.bus_number, d.name as driver_name, " +
                         "s.source, s.destination, s.departure_time, s.arrival_time, s.schedule_date " +
                         "FROM schedule s " +
                         "JOIN bus b ON s.bus_id = b.bus_id " +
                         "JOIN driver d ON s.driver_id = d.driver_id " +
                         "WHERE s.schedule_date = CURDATE() " +
                         "ORDER BY s.departure_time";
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("schedule_id"),
                    rs.getString("bus_number"),
                    rs.getString("driver_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getTime("departure_time"),
                    rs.getTime("arrival_time"),
                    rs.getDate("schedule_date")
                };
                scheduleTableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void cancelSchedule() {
        int selectedRow = scheduleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a schedule to cancel!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int scheduleId = (int) scheduleTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this schedule?", 
                                                   "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DatabaseConnection.getConnection();
                String query = "DELETE FROM schedule WHERE schedule_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, scheduleId);
                pstmt.executeUpdate();
                loadTodaySchedules();
                JOptionPane.showMessageDialog(this, "Schedule cancelled successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BusManagementGUI().setVisible(true);
        });
    }
}