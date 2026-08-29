/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import timetablemanagersystem.TimetableManager.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import timetablemanagersystem.InputValidator;
import timetablemanagersystem.TimetableEntry;

/**
 *
 */
public class TimetableGUI extends javax.swing.JFrame {

    
     // GUI Components
    private JComboBox<String> dayBox;
    private JComboBox<String> timeBox;

    private JTextField subjectField;
    private JTextField lecturerField;
    private JTextField classroomField;

    private JButton addButton;
    private JButton deleteButton;
    private JButton clearButton;

    private JTable timetableTable;

    private DefaultTableModel tableModel;

    // Timetable manager object
    private timetablemanagersystem.TimetableManager manager;

    // Arrays
    private final String[] days = {
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday"
    };

    private final String[] times = {
        "8:30 AM - 10:30 AM",
        "10:30 AM - 12:30 PM",
        "1:30 PM - 3:30 PM",
        "3:30 PM - 5:30 PM"
    };

    // Constructor
    public TimetableGUI() {

        manager = new timetablemanagersystem.TimetableManager();

        initializeGUI();
    }

    // Method declaration
    private void initializeGUI() {

        setTitle("Timetable Manager System");

        setSize(850, 600);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(  new BorderLayout(10, 10) 
        );
              
       
        mainPanel.setBorder( BorderFactory.createEmptyBorder( 20, 20, 20, 20  )
                               
        );

        // Title
        JLabel titleLabel = new JLabel( "TIMETABLE MANAGER SYSTEM", SwingConstants.CENTER );  

        titleLabel.setFont(  new Font("Arial",Font.BOLD, 24 )
                                          
        );

        mainPanel.add( titleLabel, BorderLayout.NORTH );
                
                
        // Input Panel
        JPanel inputPanel =   new JPanel(new GridLayout(5, 2, 10, 10));

        // Create components
        dayBox = new JComboBox<>(days);

        timeBox = new JComboBox<>(times);

        subjectField = new JTextField();

        lecturerField = new JTextField();

        classroomField = new JTextField();

        // Add components
        inputPanel.add(new JLabel("Day:"));
        inputPanel.add(dayBox);

        inputPanel.add(new JLabel("Time:"));
        inputPanel.add(timeBox);

        inputPanel.add(new JLabel("Subject:"));
        inputPanel.add(subjectField);

        inputPanel.add(new JLabel("Lecturer:"));
        inputPanel.add(lecturerField);

        inputPanel.add(new JLabel("Classroom:"));
        inputPanel.add(classroomField);

        // Table
        String[] columns = { "Day", "Time", "Subject", "Lecturer", "Classroom"  };
              

        tableModel = new DefaultTableModel(columns,0);
                
          
        timetableTable = new JTable(tableModel);
                

        JScrollPane scrollPane = new JScrollPane(timetableTable);
                

        // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
                
        centerPanel.add(  inputPanel, BorderLayout.NORTH );
                    
        centerPanel.add( scrollPane, BorderLayout.CENTER );                                     

        mainPanel.add( centerPanel, BorderLayout.CENTER );
              
        // Buttons
        addButton =  new JButton("Add Timetable");
               

        deleteButton =  new JButton("Delete");
               

        clearButton = new JButton("Clear");
                

        JPanel buttonPanel = new JPanel();
                

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        mainPanel.add( buttonPanel, BorderLayout.SOUTH  );
                
             add(mainPanel);

        // Button Events
        addButton.addActionListener(e -> {
            addTimetable();
        });

        deleteButton.addActionListener(e -> {
            deleteTimetable();
        });

        clearButton.addActionListener(e -> {
            clearFields();
        });
    }

    // Add timetable method
    private void addTimetable() {

        try {

            String day =(String) dayBox.getSelectedItem();
                    

            String time = (String) timeBox.getSelectedItem();
                    

            String subject =  subjectField.getText();
                   

            String lecturer =  lecturerField.getText();
                   

            String classroom = classroomField.getText();
                    

            // Validate input
            InputValidator.validateInput( subject, lecturer, classroom     );
                    
                  
                   

            // Create object
            TimetableEntry entry =
                    new TimetableEntry(  day,  time,  subject, lecturer, classroom  );
                                             

            // Add to array
            manager.addEntry(entry);

            // Add to GUI table
            tableModel.addRow(  new Object[]
            {                  
                        day,
                        time,
                        subject,
                        lecturer,
                        classroom
                    }
            );

            JOptionPane.showMessageDialog( this, "Timetable added successfully!"   );
                
            clearFields();

        } catch (Exception e) {

            // Exception handling
            JOptionPane.showMessageDialog( this, e.getMessage(),  "Error",   JOptionPane.ERROR_MESSAGE  );             
       
        }
    }

    // Delete method
    private void deleteTimetable() {

        try {

            int selectedRow =
                    timetableTable.getSelectedRow();

            if (selectedRow == -1) {

                throw new Exception(  "Please select a timetable record."  );
                                    
            }

            manager.deleteEntry(selectedRow);

            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog( this,   "Timetable deleted successfully!" );
                           
        }
        catch (Exception e)      
        {

            JOptionPane.showMessageDialog(  this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE );                
           
        }
    }

    // Clear method
    private void clearFields() {

        subjectField.setText("");

        lecturerField.setText("");

        classroomField.setText("");

        dayBox.setSelectedIndex(0);

        timeBox.setSelectedIndex(0);
    }
     
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 456, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 363, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
