public class ClassroomCourse extends Course{

    String school;
    String session;

    public ClassroomCourse(Subject subject, String instructor, int fee, String school, String session) {
        super(subject, instructor, fee);
        this.school = school;
        this.session = session;
    }
}
