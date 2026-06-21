package com.devops;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        System.out.println("=== Java Maven DevOps Application ===");
        System.out.println("Calculator Application");
        System.out.println("=====================================");
        
        System.out.println("\nAddition: 5 + 3 = " + calc.add(5, 3));
        System.out.println("Subtraction: 10 - 4 = " + calc.subtract(10, 4));
        System.out.println("Multiplication: 6 * 7 = " + calc.multiply(6, 7));
        System.out.println("Division: 20 / 5 = " + calc.divide(20, 5));
        
        System.out.println("\nPrime Number Check:");
        System.out.println("Is 17 prime? " + calc.isPrime(17));
        System.out.println("Is 20 prime? " + calc.isPrime(20));
        
        System.out.println("\n=====================================");
        System.out.println("Application executed successfully!");
    }
}
