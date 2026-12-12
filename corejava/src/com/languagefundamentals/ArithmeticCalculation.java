package com.languagefundamentals;

public class ArithmeticCalculation {

    int addition(int a, int b) {
        int result = a + b;
        System.out.println("Addition: " + result);
        return result;
    }

    int subtraction(int a, int b) {
        int result = a - b;
        System.out.println("Subtraction: " + result);
        return result;
    }

    int multiplication(int a, int b) {
        int result = a * b;
        System.out.println("Multiplication: " + result);
        return result;
    }

    int division(int a, int b) {
        int result = a / b;
        System.out.println("Division: " + result);
        return result;
    }
    public static void main(String[] args) {

	    	ArithmeticCalculation obj = new ArithmeticCalculation();
	        int r1 = obj.addition(20, 10);
        int r2 = obj.subtraction(r1, 5);
        int r3 = obj.multiplication(r2, 2);
        int r4 = obj.division(r3, 5);
        System.out.println("Final Result: " + r4);
    }
}
