/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package timetablemanagersystem;

/**
 *
 */
public class InputValidator {
              public static void validateInput(
            String subject,
            String lecturer,
            String classroom) throws Exception {

        // Control statements and logical operators
        if (subject == null || subject.trim().isEmpty()) {

            throw new Exception( "Please enter the subject name." );
                            
        }

        if (lecturer == null || lecturer.trim().isEmpty()) {

            throw new Exception(  "Please enter the lecturer name."  );
                  
        }

        if (classroom == null || classroom.trim().isEmpty()) {

            throw new Exception(   "Please enter the classroom."   );
                        
        }
    }
}
