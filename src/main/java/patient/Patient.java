package patient;

import exams.BP;
import exams.Examinations;
import exams.MRI;

import java.util.ArrayList;

public class Patient {

    private String name;
    private int age;
    private String pictureURL;
    private ArrayList<Examinations> examinations;

    public static int patientCount;

    public Patient(String name, int age, String pictureURL) {
        this.name = name;
        this.age = age;
        this.pictureURL = pictureURL;
        examinations = new ArrayList<>();

        patientCount++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPictureURL() {
        return pictureURL;
    }

    public int getPatientCount() {
        return patientCount;
    }

    public void addExamination(Examinations examination) {
        examinations.add(examination);
    }

    public String printPatient() {
        return "patient.Patient: " + this.getName();
    }

    public String printExaminations() {
        String info = "";
        for (Examinations examination : examinations) {
            info = info + ": ";
            info = info + examination.print();
        }
        return info;
    }


    // --- GETTING MRI IMAGE ---
    public String getMRIImageURL() {
        String info = "";
        for (Examinations examination : examinations) {
            if (examination instanceof MRI) {
                return ((MRI) examination).getImageURL();
            }
        }
        return null;
    }

    // --- GETTING BP DETAILS ---
    public String getBPDetails() {
        String info = "";
        for (Examinations examination : examinations) {
            if (examination instanceof BP) {
                return ((BP) examination).getSystolic() + " over " + ((BP) examination).getDiastolic();
            }

        }
        return null;
    }




}
