import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        
        // Input: Number of subjects
        System.out.print("Enter the total number of subjects: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer for the number of subjects.");
            scanner.next();
            System.out.print("Enter the total number of subjects: ");
        }
        int numSubjects = scanner.nextInt();

        if (numSubjects <= 0) {
            System.out.println("Number of subjects must be greater than zero.");
            scanner.close();
            return;
        }

        double[] marks = new double[numSubjects];
        double totalMarks = 0;
        double maxMarksPerSubject = 100.0;

        // Input: Take marks obtained (out of 100) in each subject
        for (int i = 0; i < numSubjects; i++) {
            boolean validMark = false;
            while (!validMark) {
                System.out.print("Enter marks obtained in subject " + (i + 1) + " (out of 100): ");
                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a numerical value.");
                    scanner.next();
                    System.out.print("Enter marks obtained in subject " + (i + 1) + " (out of 100): ");
                }
                marks[i] = scanner.nextDouble();

                // Validation to ensure marks are between 0 and 100
                if (marks[i] >= 0 && marks[i] <= 100) {
                    validMark = true;
                } else {
                    System.out.println("Marks should be between 0 and 100. Please try again.");
                }
            }
            // Calculate Total Marks: Sum up the marks obtained in all subjects
            totalMarks += marks[i];
        }

        // Calculate Average Percentage: Divide total marks by total number of subjects
        double averagePercentage = totalMarks / numSubjects;

        // Grade Calculation: Assign grades based on average percentage achieved
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        // Display Results: Show total marks, average percentage, and corresponding grade
        System.out.println("\n--- Student Result Summary ---");
        System.out.println("Total Marks Obtained: " + totalMarks + " / " + (numSubjects * maxMarksPerSubject));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade Assigned: " + grade);

        scanner.close();
    }
}