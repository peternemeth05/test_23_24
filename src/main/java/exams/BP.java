package exams;

import java.time.LocalDate;

public class BP extends Examinations {

    private int systolic;
    private int diastolic;
    private String duration;

    public enum Duration {
        ST,
        VST
    }

    public BP(int systolic, int diastolic, LocalDate localDate, Duration duration) {
        super(localDate);
        this.systolic = systolic;
        this.diastolic = diastolic;

        this.duration = duration.toString();




    }

    public int getSystolic() {
        return systolic;

    }

    public int getDiastolic() {
        return diastolic;
    }

    public String getDuration() {
        return duration;
    }


    public String print(){
        String info =  "BP: " + this.getDuration() + ", " + this.getLocalDate().toString();
        return info;
    }


}
