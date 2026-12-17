import java.util.Locale;
import java.util.Scanner;
public class task10 {
    public static void main(String[] args) {
        final int STUDENT_COUNT = 3;
        Scanner scanner = new Scanner(System.in);
        String[] names = new String[STUDENT_COUNT];
        int[] ages = new int[STUDENT_COUNT];
        double[] grades = new double[STUDENT_COUNT];
        for (int i = 0; i < STUDENT_COUNT; i++) {
            System.out.println("Enter details for student " + (i + 1) + ":");
            System.out.print("Name: ");
            names[i] = scanner.next();
            System.out.print("Age: ");
            ages[i] = scanner.nextInt();
            double grade;
            while (true) {
                System.out.print("Grade (0-100): ");
                grade = scanner.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    break;
                }
                System.out.println("Invalid grade. Please enter a value between 0 and 100.");
            }
            grades[i] = grade;
            System.out.println();
        }

        double sum = 0.0;
        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");
        for (int i = 0; i < STUDENT_COUNT; i++) {
            sum += grades[i];
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(formatGrade(grades[i]))
                    .append("\n");
        }
        double average = sum / STUDENT_COUNT;
        report.append("\nAverage grade: ")
                .append(String.format(Locale.US, "%.2f", average));
        String finalReport = report.toString();
        System.out.println(finalReport);
        scanner.close();
    }

    private static String formatGrade(double grade) {
        if (grade == (int) grade) {
            return Integer.toString((int) grade);
        }
        return String.format(Locale.US, "%.2f", grade);
    }
}