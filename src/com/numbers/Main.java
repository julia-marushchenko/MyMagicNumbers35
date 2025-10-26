/*
 * Java program to find numbers dividable by 3
 */

package com.numbers;


import java.util.ArrayList;

/*
 * Main class
 */
public class Main {

    /*
     * Main method to run java program
     */
    public static void main(String[] args) {

        // Creating a list of numbers
        ArrayList<Integer> list = new ArrayList<>();

        // Adding numbers to the list
        for (int index = 0; index < 100; index++) {

            // Saving number values to elements of the list
            list.add(index);

        }

        // Checking if numbers are dividable by 3
        for (Integer element : list) {

            // Condition
            if (element % 3 == 0) {

                // Printing the result to console
                System.out.println(element + " is dividable by 3.");

            } else {

                // Printing the result to console
                System.out.println(element + " is not  dividable by 3.");

            }
        }

    }
}