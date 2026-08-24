import java.util.Scanner;
import java.util.StringTokenizer;

class Student {
    private String name;
    private int rollNo;
    private double marks;

    protected String department;

    public Student() {
        this.name = "Unknown";
        this.rollNo = 0;
        this.marks = 0.0;
        this.department = "Not Assigned";
    }

    public Student(String name, int rollNo, double marks, String department) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
        this.department = department;
    }

    public void acceptDetails(Scanner sc, int index) {
        System.out.println("\nEnter details for Student " + (index + 1) + ":");

        System.out.print("Full Name (first middle last as applicable): ");
        String fullNameLine = sc.nextLine();

        StringTokenizer tokenizer = new StringTokenizer(fullNameLine);
        StringBuilder processedName = new StringBuilder();
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            if (processedName.length() > 0) {
                processedName.append(" ");
            }
            processedName.append(Character.toUpperCase(token.charAt(0)))
                          .append(token.substring(1).toLowerCase());
        }
        this.name = processedName.toString();

        System.out.print("Roll No: ");
        this.rollNo = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Marks: ");
        this.marks = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Department: ");
        this.department = sc.nextLine().trim();
    }

    public void displayDetails() {
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Marks      : " + marks);
        System.out.println("Department : " + department);
        System.out.println("-------------------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        int numberOfStudents = 5;

        if (args.length > 0) {
            try {
                numberOfStudents = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid command-line argument. Using default value of 5 students.");
                numberOfStudents = 5;
            }
        } else {
            System.out.println("No command-line argument provided for number of students.");
            System.out.println("Usage: java StudentDemo <numberOfStudents>");
            System.out.println("Using default value of 5 students.\n");
        }

        Student[] students = new Student[numberOfStudents];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < numberOfStudents; i++) {
            students[i] = new Student();
            students[i].acceptDetails(sc, i);
        }

        System.out.println("\n===== Student Details =====");
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i].displayDetails();
        }

        Student defaultStudent = new Student();
        System.out.println("\nDefault Constructor Student:");
        defaultStudent.displayDetails();

        sc.close();
    }
}
