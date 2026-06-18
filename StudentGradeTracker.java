//STUDENT GRADE TRACKER:-
import java.util.ArrayList;
import java.util.Scanner;

class StudentGradeTracker {

    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            sc.nextLine(); // clear buffer
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();

            System.out.print("Enter marks of " + name + ": ");
            double marks = sc.nextDouble();

            students.add(new Student(name, marks));
        }

        double sum = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;
        String topper = students.get(0).name;
        String lowestScorer = students.get(0).name;

        for (Student s : students) {
            sum += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s.name;
            }
            if (s.marks < lowest) {
                lowest = s.marks;
                lowestScorer = s.name;
            }
        }

        double average = sum / students.size();

        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.printf("%-15s %-10s%n", "Name", "Marks");
        System.out.println("---------------------------");
        for (Student s : students) {
            System.out.printf("%-15s %-10.2f%n", s.name, s.marks);
        }
        System.out.println("---------------------------");
        System.out.printf("Average Marks : %.2f%n", average);
        System.out.printf("Highest Marks : %.2f (%s)%n", highest, topper);
        System.out.printf("Lowest Marks  : %.2f (%s)%n", lowest, lowestScorer);

        sc.close();
    }
}