package exams;

import java.time.LocalDate;

public abstract class Examinations {

    private LocalDate localDate;

    public Examinations(LocalDate localDate) {
        this.localDate = localDate;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }
    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public abstract String print();


}
