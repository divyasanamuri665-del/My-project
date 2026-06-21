package com.devops;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    
    private Calculator calculator;
    
    @Before
    public void setUp() {
        calculator = new Calculator();
    }
    
    // Addition Tests
    @Test
    public void testAddPositiveNumbers() {
        assertEquals(8, calculator.add(5, 3));
    }
    
    @Test
    public void testAddNegativeNumbers() {
        assertEquals(-8, calculator.add(-5, -3));
    }
    
    @Test
    public void testAddMixedNumbers() {
        assertEquals(2, calculator.add(5, -3));
    }
    
    // Subtraction Tests
    @Test
    public void testSubtractPositiveNumbers() {
        assertEquals(7, calculator.subtract(10, 3));
    }
    
    @Test
    public void testSubtractNegativeNumbers() {
        assertEquals(-2, calculator.subtract(-5, -3));
    }
    
    // Multiplication Tests
    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(20, calculator.multiply(4, 5));
    }
    
    @Test
    public void testMultiplyByZero() {
        assertEquals(0, calculator.multiply(5, 0));
    }
    
    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(15, calculator.multiply(-3, -5));
    }
    
    // Division Tests
    @Test
    public void testDividePositiveNumbers() {
        assertEquals(4, calculator.divide(20, 5));
    }
    
    @Test
    public void testDivideByZero() {
        try {
            calculator.divide(10, 0);
            fail("Should throw IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Cannot divide by zero", e.getMessage());
        }
    }
    
    // Prime Number Tests
    @Test
    public void testIsPrimeSingleDigit() {
        assertTrue(calculator.isPrime(2));
        assertTrue(calculator.isPrime(3));
        assertTrue(calculator.isPrime(5));
        assertTrue(calculator.isPrime(7));
    }
    
    @Test
    public void testIsNotPrimeSingleDigit() {
        assertFalse(calculator.isPrime(0));
        assertFalse(calculator.isPrime(1));
        assertFalse(calculator.isPrime(4));
        assertFalse(calculator.isPrime(6));
        assertFalse(calculator.isPrime(9));
    }
    
    @Test
    public void testIsPrimeDoubleDigit() {
        assertTrue(calculator.isPrime(11));
        assertTrue(calculator.isPrime(13));
        assertTrue(calculator.isPrime(17));
        assertTrue(calculator.isPrime(19));
    }
    
    @Test
    public void testIsNotPrimeDoubleDigit() {
        assertFalse(calculator.isPrime(10));
        assertFalse(calculator.isPrime(12));
        assertFalse(calculator.isPrime(15));
        assertFalse(calculator.isPrime(20));
    }
}
