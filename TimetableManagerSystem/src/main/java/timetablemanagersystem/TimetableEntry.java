/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package timetablemanagersystem;

/**
 *
 */
public class TimetableEntry {
     // Variables and data types
    private String day;
    private String time;
    private String subject;
    private String lecturer;
    private String classroom;

    // Constructor
    public TimetableEntry(String day, String time, String subject, String lecturer, String classroom) {                                              

        this.day = day;
        this.time = time;
        this.subject = subject;
        this.lecturer = lecturer;
        this.classroom = classroom;
    }

    // Getter methods
    public String getDay() {
        return day;
    }

    public String getTime() {
        return time;
    }

    public String getSubject() {
        return subject;
    }

    public String getLecturer() {
        return lecturer;
    }

    public String getClassroom() {
        return classroom;
    }
}
