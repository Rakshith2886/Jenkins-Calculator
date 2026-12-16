package com.example.Jenkins_Calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(30, calculator.add(10, 20));
        assertEquals(-5, calculator.add(-10, 5));
        assertEquals(0, calculator.add(0, 0));
    }

    @Test
    void testSubtract() {
        assertEquals(10, calculator.subtract(20, 10));
        assertEquals(-15, calculator.subtract(-10, 5));
        assertEquals(0, calculator.subtract(5, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(200, calculator.multiply(10, 20));
        assertEquals(-50, calculator.multiply(-10, 5));
        assertEquals(0, calculator.multiply(10, 0));
    }

    @Test
    void testDivide() {
        assertEquals(5, calculator.divide(20, 4));
        assertEquals(-2, calculator.divide(-10, 5));
        assertEquals(0, calculator.divide(0, 5));
    }

    @Test
    void testDivideByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}