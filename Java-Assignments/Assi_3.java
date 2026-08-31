import java.util.Scanner;

public class Assi_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Subject 1: ");
        int sub1 = sc.nextInt();

        System.out.print("Subject 2: ");
        int sub2 = sc.nextInt();

        System.out.print("Subject 3: ");
        int sub3 = sc.nextInt();

        if (sub1 < 0 || sub1 > 100 ||
            sub2 < 0 || sub2 > 100 ||
            sub3 < 0 || sub3 > 100) {

            System.out.println("Invalid marks entered");
            return;
        }

        double average = (sub1 + sub2 + sub3) / 3.0;
        String grade;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        boolean passed;

        if (sub1 >= 40 && sub2 >= 40 && sub3 >= 40 && average >= 50) {
            passed = true;
        } else {
            passed = false;
        }

        if (!passed) {

            int count = 0;

            if (sub1 >= 35 && sub1 <= 39) {
                count++;
            }

            if (sub2 >= 35 && sub2 <= 39) {
                count++;
            }

            if (sub3 >= 35 && sub3 <= 39) {
                count++;
            }

            if (count == 1) {

                if (sub1 >= 35 && sub1 <= 39) {
                    sub1 = sub1 + 5;
                    System.out.println("Grace marks applied to Subject 1");
                    System.out.println("Re-evaluated Subject 1: " + sub1);
                } else if (sub2 >= 35 && sub2 <= 39) {
                    sub2 = sub2 + 5;
                    System.out.println("Grace marks applied to Subject 2");
                    System.out.println("Re-evaluated Subject 2: " + sub2);
                } else if (sub3 >= 35 && sub3 <= 39) {
                    sub3 = sub3 + 5;
                    System.out.println("Grace marks applied to Subject 3");
                    System.out.println("Re-evaluated Subject 3: " + sub3);
                }

                average = (sub1 + sub2 + sub3) / 3.0;

                if (sub1 >= 40 && sub2 >= 40 && sub3 >= 40 && average >= 50) {
                    passed = true;
                }
            }
        }

        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        String remark;

        switch (grade) {
            case "A":
                remark = "Excellent";
                break;
            case "B":
                remark = "Good";
                break;
            case "C":
                remark = "Average";
                break;
            case "D":
                remark = "Below Average";
                break;
            default:
                remark = "Fail";
        }

        System.out.println("\n==================");
        System.out.println("Subject 1: " + sub1);
        System.out.println("Subject 2: " + sub2);
        System.out.println("Subject 3: " + sub3);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Remark: " + remark);

        if (passed) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }

        System.out.println("==================");

        sc.close();
    }
}