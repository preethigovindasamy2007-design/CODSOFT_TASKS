import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int total = 0;
        int[] marks = new int[5];

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Subject " + (i + 1) + " Mark: ");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        double average = total / 5.0;
        double percentage = (total / 500.0) * 100;

        System.out.println("\n----- Student Result -----");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Percentage: " + percentage + "%");

        if (average >= 90) {
            System.out.println("Grade: A+");
        } else if (average >= 80) {
            System.out.println("Grade: A");
        } else if (average >= 70) {
            System.out.println("Grade: B");
        } else if (average >= 60) {
            System.out.println("Grade: C");
        } else if (average >= 50) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        sc.close();
    }
}