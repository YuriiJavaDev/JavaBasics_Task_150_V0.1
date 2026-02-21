package com.yurii.pavlenko;

/**
 * Demonstrates accessing static constants from another class.
 */
public class Solution {
    public static void main(String[] args) {
        // Accessing the constant directly via class name
        double pi = MathFormulas.PI_VALUE;

        System.out.println("The value of PI is: " + pi);
    }
}