import java.util.*;

class Student {
    String USN, name, branch;
    double CGPA;

    Student(String USN, String name, String branch, double CGPA) {
        this.USN = USN;
        this.name = name;
        this.branch = branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();

        int choice;

        do {
            System.out.println("\n--- PLACEMENT REGISTRATION ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);

                    students.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        map.get(usn).display();
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    if (map.containsKey(usn)) {
                        Student st = map.remove(usn);
                        students.remove(st);
                        System.out.println("Student removed successfully");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    Iterator<Student> it = students.iterator();

                    if (students.isEmpty()) {
                        System.out.println("No students registered");
                    }

                    while (it.hasNext()) {
                        it.next().display();
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
