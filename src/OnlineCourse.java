public class OnlineCourse extends Course{

    int weeks;
    int videoLesson;

    public OnlineCourse(Subject subject, String instructor, int fee, int weeks, int videoLesson) {
        super(subject, instructor, fee);
        this.weeks = weeks;
        this.videoLesson = videoLesson;
    }
}
