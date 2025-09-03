# Polynomial Root Checker

This repository contains a small Java program that checks whether a given integer is a root of a quadratic polynomial of the form:

```
ax^2 + bx + c = 0
```

## Description
- The program reads four integer values:
  - `a`, `b`, `c` — coefficients of the polynomial
  - `x` — candidate root
- It evaluates the polynomial at `x`.
- If the result is zero, it prints **"root!"**; otherwise, it prints **"not root!"**.
- The implementation follows the constraint of **not using if statements or loops** and relies on the **ternary operator**.

## How to compile and run

1. Make sure you have Java (JDK) installed.
2. Compile:
   ```bash
   javac PolynomialRootChecker.java
   ```
3. Run:
   ```bash
   java PolynomialRootChecker
   ```

## Sample I/O

**Input**
```
1 -5 6 3
```

**Output**
```
root!
```

**Input**
```
1 -5 6 7
```

**Output**
```
not root!
```

## Author
Eduar Escuraina — Software Engineering Student
