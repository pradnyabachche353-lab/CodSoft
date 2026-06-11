import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("====================================");

        System.out.print("Enter the number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] subjects = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = 0;
        int lowest = 100;

        for (int i = 0; i < n; i++) {

            System.out.print("\nEnter Subject Name: ");
            subjects[i] = sc.nextLine();

            while (true) {

                System.out.print("Enter marks for " + subjects[i] + ": ");
                marks[i] = sc.nextInt();

                if (marks[i] >= 0 && marks[i] <= 100)
                    break;

                System.out.println("Invalid marks! Enter marks between 0 and 100.");
            }

            sc.nextLine();

            total += marks[i];

            if (marks[i] > highest)
                highest = marks[i];

            if (marks[i] < lowest)
                lowest = marks[i];
        }

        double average = (double) total / n;
        double percentage = ((double) total / (n * 100)) * 100;

        String grade;

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else if (percentage >= 50)
            grade = "D";
        else if (percentage >= 35)
            grade = "E";
        else
            grade = "F";

        System.out.println("\n========== SUBJECT DETAILS ==========");

        for (int i = 0; i < n; i++) {
            System.out.println(subjects[i] + " : " + marks[i]);
        }

        System.out.println("\n====================================");
        System.out.println("          STUDENT REPORT");
        System.out.println("====================================");
        System.out.println("Total Marks      : " + total);
        System.out.println("Maximum Marks    : " + (n * 100));
        System.out.printf("Average Marks    : %.2f\n", average);
        System.out.printf("Percentage       : %.2f%%\n", percentage);
        System.out.println("Highest Marks    : " + highest);
        System.out.println("Lowest Marks     : " + lowest);
        System.out.println("Grade            : " + grade);
        System.out.println("====================================");

        if (grade.equals("A+") || grade.equals("A"))
            System.out.println("Excellent Performance!");
        else if (grade.equals("B"))
            System.out.println("Good Job!");
        else if (grade.equals("C"))
            System.out.println("Keep Improving!");
        else if (grade.equals("D"))
            System.out.println("Need More Practice!");
        else if (grade.equals("E"))
            System.out.println("Need More and More Practice!");
        else
            System.out.println("Better Luck Next Time!");

        sc.close();
    }
}