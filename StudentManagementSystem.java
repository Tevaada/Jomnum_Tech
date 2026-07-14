
import java.util.Scanner;

public class StudentManagementSystem {

    // Store subject scores
    static double javaScore;
    static double databaseScore;
    static double networkScore;
    static double frontendScore;
    static double backendScore;

    public static double calculateAverage() {
        return (javaScore + databaseScore + networkScore + frontendScore + backendScore) / 5;
    }

    public static char calculateGrade() {
        double average = calculateAverage();
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else if (average >= 50) {
            return 'E';
        } else {
            return 'F';
        }
    }

    public static String getResult() {
        double average = calculateAverage();
        if (average >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void displayReport(String studentId, String studentName) {

        double total = javaScore + databaseScore + networkScore + frontendScore + backendScore;

        System.out.println("===========================================");
        System.out.println("          Student Report");
        System.out.println("===========================================");
        System.out.printf("%-20s : %s%n", "Student ID", studentId);
        System.out.printf("%-20s : %s%n", "Student Name", studentName);
        System.out.printf("%-20s : %.2f%n", "Java Score", javaScore);
        System.out.printf("%-20s : %.2f%n", "Database Score", databaseScore);
        System.out.printf("%-20s : %.2f%n", "Network Score", networkScore);
        System.out.printf("%-20s : %.2f%n", "Frontend Score", frontendScore);
        System.out.printf("%-20s : %.2f%n", "Backend Score", backendScore);
        System.out.printf("%-20s : %.2f%n", "Total Score", total);
        System.out.printf("%-20s : %.2f%n", "Average Score", calculateAverage());
        System.out.printf("%-20s : %c%n", "Grade", calculateGrade());
        System.out.printf("%-20s : %s%n", "Result", getResult());
        System.out.println("===========================================");
    }




    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String continueChoice;

        do {
            System.out.print("Student ID: ");
            String studentId = input.nextLine();

            System.out.print("Student Name: ");
            String studentName = input.nextLine();

            System.out.print("Java score: ");
            javaScore = input.nextDouble();

            System.out.print("Database score: ");
            databaseScore = input.nextDouble();

            System.out.print("Network score: ");
            networkScore = input.nextDouble();

            System.out.print("Frontend score: ");
            frontendScore = input.nextDouble();

            System.out.print("Backend score: ");
            backendScore = input.nextDouble();

            displayReport(studentId, studentName);

            // Consume the newline left by nextDouble().
            input.nextLine();

            System.out.print("Add another student? (yes/no): ");
            continueChoice = input.nextLine();
            System.out.println();
        } while (continueChoice.equalsIgnoreCase("yes") || continueChoice.equalsIgnoreCase("y"));
        System.out.println("Program finished.");
        input.close();
    }
}
