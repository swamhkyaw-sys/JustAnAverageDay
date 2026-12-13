
package org.example;

import java.util.Arrays;

public class AverageCalculator {

    public int maximumUsingForLoop(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        int largest = nums[0];

        for ( int i = 1; i < nums.length; i++ ) {
            if ( nums[i] > largest ) {
                largest = nums[i];
            }
        }

        return largest;
    }

    public int minimumUsingForLoop(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        int smallest = nums[0];

        for ( int i = 1; i < nums.length; i++ ) {
            if ( nums[i] < smallest ) {
                smallest = nums[i];
            }
        }

        return smallest;
    }

    public int sumUsingForLoop(int[] nums) {
        int total = 0;

        for ( int i = 0; i < nums.length; i++ ) {
            total = total + nums[i];
        }

        return total;
    }

    public int averageUsingForLoop(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        long total = 0;

        for ( int i = 0; i < nums.length; i++ ) {
            total = total + nums[i];
        }

        return (int) (total / nums.length);
    }

    public int maximumUsingStream(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        return Arrays.stream(nums).max().getAsInt();
    }

    public int minimumUsingStream(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        return Arrays.stream(nums).min().getAsInt();
    }

    public int sumUsingStream(int[] nums) {
        return Arrays.stream(nums).sum();
    }

    public int averageUsingStream(int[] nums) {
        if ( nums.length == 0 ) {
            throw new IllegalArgumentException("Array is empty.");
        }

        double average = Arrays.stream(nums).average().getAsDouble();

        return (int) average;
    }
}
