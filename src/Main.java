import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        Subject subject1 = new Subject("Java", 7.5);
        Subject subject2 = new Subject("Java Online", 7.5);
        Subject subject3 = new Subject("JavaScript", 7.5);
        Subject subject4 = new Subject("JavaScript Online", 7.5);


        System.out.println("Courses Available is: ");

        System.out.println("1. Java");
        System.out.println("2. Java Online");
        System.out.println("3. JavaScript");
        System.out.println("4. JavaScript Online");

        System.out.println("Enter course code: ");
        int choice = scanner.nextInt();

        Course course1 = null;
        if (choice == 1) {
            course1 = new ClassroomCourse(subject1,"Jimmy",16000,"Lnu","Winter");

        } else if (choice == 2) {

            course1 = new OnlineCourse(subject2,"Jimmy",16000,6,12);

        } else if (choice == 3) {

            course1 = new ClassroomCourse(subject3,"Marcus",16000,"GU","Spring");

        } else if (choice == 4) {

            course1 = new OnlineCourse(subject4,"Marcus",16000,8,16);

        }

        scanner.nextLine();
        System.out.println("Enter name: ");
        String name = scanner.nextLine();

        Learner learner = new Learner(name,course1);

        System.out.println("Assignment marks: ");
        int mark1 = scanner.nextInt();

        System.out.println("Quiz marks: ");
        int mark2 = scanner.nextInt();

        learner.assignmentScore(mark1);
        learner.quizScore(mark2);

        double grade = learner.calculateGrade();
        System.out.println("Grade score: "+ grade);


        if (grade >= 5) {
            System.out.println("Congratulations "+ learner.name
                                +", you have successfully passed the "+ learner.course.subject.title+ " course.");
        }else {
            System.out.println("Congratulations "+ learner.name
                                +", you have successfully completer the "+ learner.course.subject.title +" course.");
        }






    }
}