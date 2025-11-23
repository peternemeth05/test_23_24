import exams.BP;
import exams.MRI;
import patient.Patient;
import ui.PatientPanel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // --- EXAM SETUP ---
        MRI mri1 = new MRI("https://martinh.netfirms.com/BIOE60010/mri1.jpg", 2, LocalDate.of(2023, 9, 14));
        BP bp1 = new BP(130, 70, LocalDate.of(2023, 9, 15), BP.Duration.ST);

        MRI mri2 = new MRI("https://martinh.netfirms.com/BIOE60010/mri2.jpg", 4, LocalDate.of(2023, 11, 19));
        BP bp2 = new BP(150, 70, LocalDate.of(2023, 11, 20), BP.Duration.VST);

        // --- PATIENT SETUP ---
        Patient patient1 = new Patient("Daphne Von Oram", 62, "https://martinh.netfirms.com/BIOE60010/DaphneVonOram.jpg");
        patient1.addExamination(mri1);
        patient1.addExamination(bp1);

        Patient patient2 = new Patient("Sebastian Compton", 31, "https://martinh.netfirms.com/BIOE60010/SebastianCompton.jpg");
        patient2.addExamination(mri2);
        patient2.addExamination(bp2);

        ArrayList<Patient> patientList = new ArrayList<>();
        patientList.add(patient1);
        patientList.add(patient2);


        // --- PRINTING PATIENT DATA IN CONSOLE ---
        // Can easily add different types of exams, just need a print model in those classes
        for (Patient patient : patientList) {
            System.out.print(patient.printPatient());
            System.out.println(patient.printExaminations());
        }


        // --- WINDOW SETUP ---
        // Create a new JFrame (the main application window)
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setTitle("patient.Patient Info");
        frame.setSize(800, 600);
        frame.setVisible(true);

        // Number of rows is dependednt on how big patient.Patient list is
        int patientCount = Patient.patientCount;
        frame.setLayout(new GridLayout(patientCount,1));

        // --- PATIENT PANEL SETUP ---
        // iterate through each patient and add it to grid
        for (Patient patient : patientList) {
            frame.add(new PatientPanel(patient));
        }



    }
}