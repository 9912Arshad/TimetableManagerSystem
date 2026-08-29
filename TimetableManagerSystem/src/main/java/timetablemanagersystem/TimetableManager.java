/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package timetablemanagersystem;

/**
 *
 */
public class TimetableManager {
              // Array
    private TimetableEntry[] entries;

    // Number of currently stored records
    private int count;

    public TimetableManager() {

        // Maximum 50 timetable records
        entries = new TimetableEntry[50];

        count = 0;
    }

    // Add timetable record
    public void addEntry(TimetableEntry entry)
            throws Exception {

        // Control statement
        if (count >= entries.length) {
            throw new Exception(  "Timetable storage is full." );
                             
        }

        entries[count] = entry;

        // Operator
        count++;
    }

    // Delete timetable record
    public void deleteEntry(int index)
            throws Exception {

        if (index < 0 || index >= count) {
            throw new Exception( "Invalid timetable record selected." );
                            
        }

        // Move records to fill deleted position
        for (int i = index; i < count - 1; i++) {
            entries[i] = entries[i + 1];
        }

        entries[count - 1] = null;

        count--;
    }

    // Get all records
    public TimetableEntry[] getEntries() {
        return entries;
    }

    // Get number of records
    public int getCount() {
        return count;
    }
}
