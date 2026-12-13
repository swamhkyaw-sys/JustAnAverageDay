
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AverageCalculatorTest {

    @Test
    void testMaximumUsingForLoop() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(9 , calculator.maximumUsingForLoop(numbers));
    }

    @Test
    void testMinimumUsingForLoop() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(2 , calculator.minimumUsingForLoop(numbers));
    }

    @Test
    void testSumUsingForLoop() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(25 , calculator.sumUsingForLoop(numbers));
    }

    @Test
    void testAverageUsingForLoop() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(5 , calculator.averageUsingForLoop(numbers));
    }

    @Test
    void testMaximumUsingStream() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(9 , calculator.maximumUsingStream(numbers));
    }

    @Test
    void testMinimumUsingStream() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(2 , calculator.minimumUsingStream(numbers));
    }

    @Test
    void testSumUsingStream() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(25 , calculator.sumUsingStream(numbers));
    }

    @Test
    void testAverageUsingStream() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {4, 9, 2, 7, 3};

        assertEquals(5 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testNegativeNumbers() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {-9, -1, -3};

        assertEquals(-1 , calculator.maximumUsingForLoop(numbers));
        assertEquals(-9 , calculator.minimumUsingForLoop(numbers));
        assertEquals(-13 , calculator.sumUsingForLoop(numbers));
        assertEquals(-4 , calculator.averageUsingForLoop(numbers));

        assertEquals(-1 , calculator.maximumUsingStream(numbers));
        assertEquals(-9 , calculator.minimumUsingStream(numbers));
        assertEquals(-13 , calculator.sumUsingStream(numbers));
        assertEquals(-4 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testSingleNumber() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {7};

        assertEquals(7 , calculator.maximumUsingForLoop(numbers));
        assertEquals(7 , calculator.minimumUsingForLoop(numbers));
        assertEquals(7 , calculator.sumUsingForLoop(numbers));
        assertEquals(7 , calculator.averageUsingForLoop(numbers));

        assertEquals(7 , calculator.maximumUsingStream(numbers));
        assertEquals(7 , calculator.minimumUsingStream(numbers));
        assertEquals(7 , calculator.sumUsingStream(numbers));
        assertEquals(7 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testAllZeros() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {0, 0, 0};

        assertEquals(0 , calculator.maximumUsingForLoop(numbers));
        assertEquals(0 , calculator.minimumUsingForLoop(numbers));
        assertEquals(0 , calculator.sumUsingForLoop(numbers));
        assertEquals(0 , calculator.averageUsingForLoop(numbers));

        assertEquals(0 , calculator.maximumUsingStream(numbers));
        assertEquals(0 , calculator.minimumUsingStream(numbers));
        assertEquals(0 , calculator.sumUsingStream(numbers));
        assertEquals(0 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testMixedNumbers() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {-5, 0, 4, 3};

        assertEquals(4 , calculator.maximumUsingForLoop(numbers));
        assertEquals(-5 , calculator.minimumUsingStream(numbers));
        assertEquals(2 , calculator.sumUsingForLoop(numbers));
        assertEquals(0 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testEmptyArraySum() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {};

        assertEquals(0 , calculator.sumUsingForLoop(numbers));
        assertEquals(0 , calculator.sumUsingStream(numbers));
    }

    @Test
    void testEmptyArrayOtherMethods() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {};

        assertThrows(IllegalArgumentException.class , () -> calculator.maximumUsingForLoop(numbers));
        assertThrows(IllegalArgumentException.class , () -> calculator.minimumUsingForLoop(numbers));
        assertThrows(IllegalArgumentException.class , () -> calculator.averageUsingForLoop(numbers));

        assertThrows(IllegalArgumentException.class , () -> calculator.maximumUsingStream(numbers));
        assertThrows(IllegalArgumentException.class , () -> calculator.minimumUsingStream(numbers));
        assertThrows(IllegalArgumentException.class , () -> calculator.averageUsingStream(numbers));
    }

    @Test
    void testAverageWithDecimalResult() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {1, 2, 2};

        assertEquals(1 , calculator.averageUsingForLoop(numbers));
        assertEquals(1 , calculator.averageUsingStream(numbers));
    }

    @Test
    void testLargeNumberAverage() {
        AverageCalculator calculator = new AverageCalculator();
        int[] numbers = {Integer.MAX_VALUE, Integer.MAX_VALUE};

        assertEquals(Integer.MAX_VALUE , calculator.averageUsingForLoop(numbers));
        assertEquals(Integer.MAX_VALUE , calculator.averageUsingStream(numbers));
    }
}
