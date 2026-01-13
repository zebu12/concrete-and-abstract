public class Subject {


    String title;
    double credits;

    public Subject(String title, double credits) {
        this.title = title;
        this.credits = credits;
    }

    public String toString() {
        return "Title: " + this.title + " " + "Credits: " + this.credits;
    }
}
