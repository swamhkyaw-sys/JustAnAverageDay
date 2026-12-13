
package org.example;

public class App {
    public static void main(String[] args) {
        AverageCalculator calculator = new AverageCalculator();

        int[] numbers = {4, 9, 2, 7, 3};

        System.out.println("For Loop Results:");
        System.out.println("Maximum : " + calculator.maximumUsingForLoop(numbers));
        System.out.println("Minimum : " + calculator.minimumUsingForLoop(numbers));
        System.out.println("Sum : " + calculator.sumUsingForLoop(numbers));
        System.out.println("Average : " + calculator.averageUsingForLoop(numbers));

        System.out.println();

        System.out.println("Stream Results:");
        System.out.println("Maximum : " + calculator.maximumUsingStream(numbers));
        System.out.println("Minimum : " + calculator.minimumUsingStream(numbers));
        System.out.println("Sum : " + calculator.sumUsingStream(numbers));
        System.out.println("Average : " + calculator.averageUsingStream(numbers));
    }
}
