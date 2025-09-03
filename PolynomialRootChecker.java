/**
 * PolynomialRootChecker.java
 *
 * This program checks if a given integer is a root of a quadratic polynomial
 * of the form: ax^2 + bx + c = 0.
 *
 * Input: four integers -> a, b, c (coefficients) and x (candidate root).
 * Output: "root!" if x is a root of the polynomial, otherwise "not root!".
 *
 * Restriction: Do not use if statements or loops. The solution must rely
 * on the ternary operator.
 *
 * Example:
 * Input: 1 -5 6 3
 * Output: root!
 *
 * Input: 1 -5 6 7
 * Output: not root!
 *
 * Author: Eduar Escuraina
 * Date: September 2025
 */

import java.util.Scanner;

public class PolynomialRootChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read coefficients of the polynomial
        System.out.print("Enter coefficient a: ");
        int a = scanner.nextInt();

        System.out.print("Enter coefficient b: ");
        int b = scanner.nextInt();

        System.out.print("Enter coefficient c: ");
        int c = scanner.nextInt();

        // Read candidate root
        System.out.print("Enter candidate root x: ");
        int x = scanner.nextInt();

        // Polynomial evaluation: ax^2 + bx + c
        int result = a * x * x + b * x + c;

        // Use ternary operator to decide if it is a root
        String message = (result == 0) ? "root!" : "not root!";

        // Print result
        System.out.println(message);

        // Close scanner to avoid resource leaks
        scanner.close();
    }
}