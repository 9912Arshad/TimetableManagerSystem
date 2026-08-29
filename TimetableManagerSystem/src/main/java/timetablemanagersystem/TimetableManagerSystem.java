/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package timetablemanagersystem;

import GUI.TimetableGUI;
/**
 *
 */
public class TimetableManagerSystem {

    public static void main(String[] args) {
        // Start the Timetable Manager GUI
        java.awt.EventQueue.invokeLater(() -> {
            new TimetableGUI().setVisible(true);
        });
    }
}
