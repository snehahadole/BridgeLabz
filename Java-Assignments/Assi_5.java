public class Assi_5 {

    static int rollNumber = 1;

    static void enrollStudent(String name, String course) {
        String code;

        if (course.equals("Java")) {
            code = "JAVA";
        } else if (course.equals("Python")) {
            code = "PYTHON";
        } else {
            code = "DS";
        }

        System.out.println("Enrolled: " + name + " in " + course +
                " (Roll: " + code + "_00" + rollNumber + ")");
        rollNumber++;
    }

    static double calculateFee(String course) {
        if (course.equals("Java")) {
            return 15000;
        } else if (course.equals("Python")) {
            return 12000;
        } else {
            return 20000;
        }
    }

    static double calculateFee(String course, boolean scholarship) {
        double fee = calculateFee(course);

        if (scholarship) {
            fee = fee * 0.80;
        }

        return fee;
    }

    static double calculateFee(String course, boolean scholarship, boolean late) {
        double fee = calculateFee(course, scholarship);

        if (late) {
            fee = fee + 500;
        }

        return fee;
    }

    static double calculateAverage(int[] marks) {
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }

        return (double) sum / marks.length;
    }

    static String determineGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    static void printReport(String name, String course, double fee,
                            double average, String grade) {

        System.out.println("\n=== Report: " + name + " ===");
        System.out.println("Course: " + course);
        System.out.println("Fee Paid: Rs." + fee);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("=====================");
    }

    public static void main(String[] args) {

        int[] marks1 = {85, 90, 78};
        enrollStudent("Alice", "Java");
        double fee1 = calculateFee("Java");
        double average1 = calculateAverage(marks1);
        String grade1 = determineGrade(average1);
        printReport("Alice", "Java", fee1, average1, grade1);

        int[] marks2 = {92, 88, 95};
        enrollStudent("Bob", "Python");
        double fee2 = calculateFee("Python", true);
        double average2 = calculateAverage(marks2);
        String grade2 = determineGrade(average2);
        printReport("Bob", "Python", fee2, average2, grade2);

        int[] marks3 = {75, 82, 80};
        enrollStudent("Charlie", "DataScience");
        double fee3 = calculateFee("DataScience", false, true);
        double average3 = calculateAverage(marks3);
        String grade3 = determineGrade(average3);
        printReport("Charlie", "DataScience", fee3, average3, grade3);
    }
}