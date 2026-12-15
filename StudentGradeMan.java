import java.util.Scanner;
public class Main {
    public static double getAverage(double gr1, double gr2, double gr3) {
        return (gr1 + gr2 + gr3) / 3.0;
    }

    public static String getRemarks(double average) {
        if (average >= 75) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    public static void displayResult(double average) {
        String remarks = getRemarks(average);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Remarks: " + remarks);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--------------------------------");
        System.out.print("Enter Grade 1 : ");
        double grade1 = sc.nextDouble();

        System.out.print("Enter Grade 2 : ");
        double grade2 = sc.nextDouble();

        System.out.print("Enter Grade 3 : ");
        double grade3 = sc.nextDouble();
        System.out.println("--------------------------------");

        double avg = getAverage(grade1, grade2, grade3);
        String remarks = getRemarks(avg);

        System.out.println("Report Summary");
        System.out.printf("Average is\t : %.2f%n", avg);
        System.out.println("Remarks\t\t : " + remarks);

        sc.close();
    }
}