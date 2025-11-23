package exams;

import java.time.LocalDate;

public class MRI extends Examinations {

    private String imageURL;
    private int fieldStrength;

    public MRI(String imageURL, int fieldStrength ,LocalDate localDate){
        super(localDate);
        this.imageURL = imageURL;
        this.fieldStrength = fieldStrength;


    }

    public String getImageURL() {
        return imageURL;
    }
    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;

    }
    public int getFieldStrength() {
        return fieldStrength;
    }
    public void setFieldStrength(int fieldStrength) {
        this.fieldStrength = fieldStrength;
    }

    public String print(){
        String info =  "MRI: " + this.getFieldStrength() + " Tesla, " + this.getLocalDate().toString();
        return info;
    }

}
