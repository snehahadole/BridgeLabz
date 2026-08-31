public class Assi_2 {

    public static void main(String[] args) {

        // Employee details
        String employeeName = "Rahul Sharma";
        int employeeId = 1001;
        double basicSalary = 45000;
        int yearsOfService = 3;

        /*
         * Calculating salary components
         */
        double hra = basicSalary * 25 / 100;
        double da = basicSalary * 15 / 100;
        double ta = basicSalary * 10 / 100;
        double pf = basicSalary * 12 / 100;

        double grossSalary = basicSalary + hra + da + ta;
        double netSalary = grossSalary - pf;

        // Calculating annual salary and tax
        double annualSalary = netSalary * 12;
        double tax = 0;

        if (annualSalary > 500000 && yearsOfService > 0) {
            tax = annualSalary * 10 / 100;
        }

        double takeHome = annualSalary - tax;

        // Type casting
        int netSalaryInt = (int) netSalary;

        // Printing pay slip
        System.out.println("+==================================================+");
        System.out.println("|              EMPLOYEE PAYROLL SLIP               |");
        System.out.println("+==================================================+");

        System.out.println("| Employee Name   : " + employeeName);
        System.out.println("| Employee ID     : " + employeeId);
        System.out.println("| Years of Service: " + yearsOfService);

        System.out.println("+--------------------------------------------------+");

        System.out.printf("| Basic Salary    : Rs.%.2f%n", basicSalary);
        System.out.printf("| HRA (25%%)       : Rs.%.2f%n", hra);
        System.out.printf("| DA (15%%)        : Rs.%.2f%n", da);
        System.out.printf("| TA (10%%)        : Rs.%.2f%n", ta);

        System.out.println("+--------------------------------------------------+");

        System.out.printf("| Gross Salary    : Rs.%.2f%n", grossSalary);
        System.out.printf("| PF (12%%)        : Rs.%.2f%n", pf);

        System.out.println("+--------------------------------------------------+");

        System.out.printf("| Net Salary      : Rs.%.2f%n", netSalary);
        System.out.println("| Net (int)       : Rs." + netSalaryInt);

        System.out.println("+==================================================+");

        System.out.printf("| Annual Package  : Rs.%.2f%n", annualSalary);
        System.out.printf("| Tax (10%%)       : Rs.%.2f%n", tax);
        System.out.printf("| Take Home       : Rs.%.2f%n", takeHome);

        System.out.println("+==================================================+");
    }
}