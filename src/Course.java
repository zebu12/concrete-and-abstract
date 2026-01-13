public abstract class Course {


    Subject subject;
    String instructor;
    int fee;
    int assignmentMarks;
    int quizMarks;

    public Course(Subject subject, String instructor, int fee) {
        this.subject = subject;
        this.instructor = instructor;
        this.fee = fee;
    }


}
