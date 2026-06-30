package javaAssignment;

import java.util.Scanner;

public class FirstAssignment {

    /**
     * Display the numbers  from 10 To 1.
     */
    public static void printNumbersDescending() {

        for (int number = 10; number >= 1; number--) {
            System.out.println(number);
        }
    }


    /**
     * Displays numbers from 1 to 10 and show what is even or odd.
     */
    public static void DisplayEvenOrOdd() {
        for (int number = 1; number <= 10; number++) {
            if (number % 2 == 0) {
                System.out.println(number + " -> Even");
            } else {
                System.out.println(number + " -> Odd");
            }
        }
    }


    /**
     * Checks the types of a given number.
     *
     * @param number the value that will be checked.
     * @return Positive, Negative, or Zero based  on input.
     */
    public static String checkNumberType(int number) {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }


    /**
     * Adds two numbers together.
     *
     * @param number1 the first number used in the calculation.
     * @param number2 the second number used in the calculation.
     * @return the total value after adding both numbers.
     */
    public static int calculateSum(int number1, int number2) {

        return number1 + number2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {

            System.out.println("=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {

                case 1:
                    printNumbersDescending();
                    break;


                case 2:
                    DisplayEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    int number = scanner.nextInt();

                    System.out.println(checkNumberType(number));
                    break;
                case 4:

                    System.out.print("Enter first number: ");
                    int number1 = scanner.nextInt();

                    System.out.print("Enter second number: ");
                    int number2 = scanner.nextInt();
                    System.out.println("Sum = " + calculateSum(number1, number2));
                    break;
                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 5);

        scanner.close();
    }
}