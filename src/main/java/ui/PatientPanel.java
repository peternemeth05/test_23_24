package ui;


import patient.Patient;

import javax.swing.*;
import java.awt.*;
import java.net.MalformedURLException;
import java.net.URL;

public class PatientPanel extends JPanel {
    // This patientPanel contains
    // Image of patient.Patient (patient.getURl)
    // Details of patient.Patient
    // Image of MRI ()
    // Details of BP
    JPanel patientPanel = new JPanel();
    Patient patient;



    public PatientPanel(Patient patient) {


        this.patient = patient;
        this.setLayout(new GridLayout(1, 4));
        this.setBackground(Color.white);
        this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // --- PATIENT IMAGE ---
        JLabel patientImage = new JLabel();
        patientImage.setBackground(Color.WHITE);
        patientImage.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        URL patientImageURL = null;
        try {

            patientImageURL = new URL(patient.getPictureURL());
        } catch (MalformedURLException e){
            System.out.println(e.getMessage());
        }
        patientImage.setIcon(new ImageIcon(patientImageURL));

        this.add(patientImage);

        // --- PATIENT DETAILS ---
        JLabel patientDetails = new JLabel();
        patientDetails.setBackground(Color.WHITE);
        patientDetails.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        patientDetails.setText("<html>Name: "+ patient.getName()+"<br>Age: "+ patient.getAge() +"</html>");
        this.add(patientDetails);

        // --- MRI IMAGE ---
        JLabel mriImage = new JLabel();
        mriImage.setBackground(Color.WHITE);
        mriImage.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        URL mriImageURL = null;
        try {
            mriImageURL = new URL(patient.getMRIImageURL());
        } catch (MalformedURLException e){
            System.out.println(e.getMessage());
        }
        mriImage.setIcon(new ImageIcon(mriImageURL));
        this.add(mriImage);

        // --- BP DETAILS ---
        JLabel bpDetails = new JLabel();
        bpDetails.setBackground(Color.WHITE);
        bpDetails.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        bpDetails.setText("<html>Blood pressure <br>"+ patient.getBPDetails() +"</html>");
        this.add(bpDetails);




    }



}
