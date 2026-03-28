
		
	import java.util.Scanner;

/**
 * Project: Student Grade Management System
 * Developer: Digitpik (Hakeem Adebayo)
 * Description: Demonstrates Array handling and conditional logic in Java.
 */
public class GradeSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Grade System ===");
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        // Array to store 5 course scores
        double[] scores = new double[5];
        double total = 0;

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score for Course " + (i + 1) + ": ");
            scores[i] = input.nextDouble();
            total += scores[i];
        }

        double average = total / scores.length;
        char grade;

        // Logic for Grade Assignment
        if (average >= 70) grade = 'A';
        else if (average >= 60) grade = 'B';
        else if (average >= 50) grade = 'C';
        else if (average >= 45) grade = 'D';
        else grade = 'F';

        System.out.println("\n--- Final Report ---");
        System.out.println("Student: " + studentName);
        System.out.println("Average Score: " + average + "%");
        System.out.println("Final Grade: " + grade);
        
        if (grade == 'F') {
            System.out.println("Status: Resit Required");
        } else {
            System.out.println("Status: Passed");
        }
    }
}

