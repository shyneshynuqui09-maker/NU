import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 2 sections, 3 students per section, 3 subjects per student
        int[][][] grades = new int[2][3][3];
        String[] subjects = {"Java", "Database", "Networking"};

        // Input grades
        for (int s = 0; s < 2; s++) {
            for (int st = 0; st < 3; st++) {
                for (int sub = 0; sub < 3; sub++) {
                    System.out.print("Section " + (s + 1)
                            + " Student " + (st + 1)
                            + " - Enter " + subjects[sub] + " grade: ");
                    grades[s][st][sub] = sc.nextInt();
                }
            }
        }

        sc.close();

        // Calculate and display averages and status
        for (int s = 0; s < 2; s++) {
            double sectionTotal = 0;

            System.out.println("\nSECTION " + (s + 1));
            System.out.println("=================================");

            for (int st = 0; st < 3; st++) {
                double studentTotal = 0;
                System.out.println("Student " + (st + 1));

                for (int sub = 0; sub < 3; sub++) {
                    int grade = grades[s][st][sub];
                    studentTotal += grade;
                    sectionTotal += grade;
                    System.out.printf("%-12s %d%n", subjects[sub], grade);
                }

                double studentAverage = studentTotal / 3;
                System.out.printf("Student Average: %.2f%n", studentAverage);

                if (studentAverage >= 75) {
                    System.out.println("Status: Passed\n");
                } else {
                    System.out.println("Status: Failed\n");
                }

                System.out.println("=================================");
            }

            System.out.printf("Section Average: %.2f%n", sectionTotal / 9);
        }
    }
}
