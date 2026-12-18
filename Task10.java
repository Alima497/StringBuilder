import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int COUNT = 3;
        String[] names = new String[COUNT];
        int[] ages = new int[COUNT];
        int[] grades = new int[COUNT];

        for (int i = 0; i < COUNT; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("  Name: ");
            names[i] = scanner.nextLine();
            System.out.print("  Age: ");
            ages[i] = scanner.nextInt();

            int grade;
            do {
                System.out.print("  Grade (0-100): ");
                grade = scanner.nextInt();
                if (grade < 0 || grade > 100) {
                    System.out.println("  Invalid grade. Try again.");
                }
            } while (grade < 0 || grade > 100);
            grades[i] = grade;
            scanner.nextLine();
        }
        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====");
        int total = 0;
        for (int i = 0; i < COUNT; i++) {
            report.append(i + 1).append(". ")
                    .append(names[i])
                    .append(" | Age: ").append(ages[i])
                    .append(" | Grade: ").append(grades[i]);
            total += grades[i];
        }
        double average = (double) total / COUNT;
        report.append(String.format("Average grade: "+ average));

        System.out.println();
        System.out.println(report.toString());
        scanner.close();
    }
}
