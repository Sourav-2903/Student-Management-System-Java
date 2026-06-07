import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Sourav", 90));
        students.add(new Student(2, "Rahul", 85));
        students.add(new Student(3, "Priya", 95));

        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("-------------------------");

        for(Student s : students){
            s.display();
            System.out.println();
        }
    }
}