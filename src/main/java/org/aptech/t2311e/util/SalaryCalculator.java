package org.aptech.t2311e.util;

public class SalaryCalculator {
    public static final double INSURANCE = 600000;

    public static double calculateTax(double baseSalary) {
        return baseSalary * 0.1;
    }

    public static double calculateNetSalary(double baseSalary, double allowance, double tax, double insurance) {
        return baseSalary + allowance - tax - insurance;
    }
}
