package com.company;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmployeeTest {

    @Test
    void testAnnualSalary() {
        Employee emp = new Employee("Ali", 50000);
        assertEquals(600000, emp.calculateAnnualSalary());
    }

    @Test
    void testBonusBelow100000() {
        Employee emp = new Employee("Sara", 80000);
        assertEquals(8000, emp.calculateBonus());
    }

    @Test
    void testBonus100000OrMore() {
        Employee emp = new Employee("Ahmed", 100000);
        assertEquals(15000, emp.calculateBonus());
    }

    @Test
    void testInvalidSalary() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Usman", -5000));
    }
}
