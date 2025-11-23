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

    Patient patient;



    public PatientPanel(Patient patient) {


        this.patient = patient;
        this.setLayout(new GridLayout(1, 4));
        this.setBackground(Color.white);
        this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // --- PATIENT IMAGE ---
        JLabel patientImage = new JLabel();
        patientImage.setBackground(Color.WHITE);
        patientImage.setOpaque(true);
        patientImage.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        URL patientImageURL = null;
        try {
            URL url = new URL(patient.getPictureURL());

            // 1. Open the connection manually
            java.net.URLConnection connection = url.openConnection();

            // 2. Set the User-Agent to look like a regular web browser
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            // 3. Read the image stream using ImageIO (requires: import javax.imageio.ImageIO;)
            Image image = javax.imageio.ImageIO.read(connection.getInputStream());

            if (image != null) {
                // Success! Set the icon
                patientImage.setIcon(new ImageIcon(image));
            } else {
                System.out.println("Server returned no image data");
                patientImage.setText("Image Missing");
            }

        } catch (Exception e) {
            e.printStackTrace(); // This will print the ACTUAL error (e.g., 403 Forbidden)
            patientImage.setText("Load Error");
        }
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
            URL url = new URL(patient.getMRIImageURL());

            // 1. Open the connection manually
            java.net.URLConnection connection = url.openConnection();

            // 2. Set the User-Agent to look like a regular web browser
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            // 3. Read the image stream using ImageIO (requires: import javax.imageio.ImageIO;)
            Image image = javax.imageio.ImageIO.read(connection.getInputStream());

            if (image != null) {
                // Success! Set the icon
                mriImage.setIcon(new ImageIcon(image));
            } else {
                System.out.println("Server returned no image data");
                mriImage.setText("Image Missing");
            }

        } catch (Exception e) {
            e.printStackTrace(); // This will print the ACTUAL error (e.g., 403 Forbidden)
            mriImage.setText("Load Error");
        }

        this.add(mriImage);


        // --- BP DETAILS ---
        JLabel bpDetails = new JLabel();
        bpDetails.setBackground(Color.WHITE);
        bpDetails.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        bpDetails.setText("<html>Blood pressure <br>"+ patient.getBPDetails() +"</html>");
        this.add(bpDetails);




    }



}
