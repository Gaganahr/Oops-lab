
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, name;
    Integer marks;
    Result status;

    Student(String usn, String name, Integer marks) {
        this.USN = usn;
        this.name = name;
        this.marks = marks;

        if (marks == -1)
            status = Result.ABSENT;
        else if (marks >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        int m = marks;  // Unboxing

        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m);
        System.out.println("Result: " + status);
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        Integer marks = m;  // Autoboxing

        Student s = new Student(usn, name, marks);

        s.display();

        sc.close();
    }
}
