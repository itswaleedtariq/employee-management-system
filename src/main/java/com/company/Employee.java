package com.company;

public class Employee {

    private String name;
    private double monthlySalary;

    public Employee(String name, double monthlySalary) {
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    public double calculateBonus() {
        if (monthlySalary < 100000) {
            return monthlySalary * 0.10;
        }
        return monthlySalary * 0.15;
    }
}
