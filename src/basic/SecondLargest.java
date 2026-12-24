package basic;

import java.util.Arrays;

// Write a Java program to find the second-largest distinct element in an integer array without using sorting.
public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 50, 35}; // Create an array
        int largest = arr[0]; // Initialize variable and assume largestNum index 0 10.
        int second = arr[0]; // assume second largest num index 0 10.
        for (int i = 0; i < arr.length; i++) {  // iterate the loop until get largest num
            if (arr[i] > largest) {  //  largest num is greater than arr[i] 0(10).
                largest = arr[i]; // initialize greater element into largest = 50
            }
        }
            for (int i = 0; i <=arr.length-1; i++) { // use second loop to find out second largest num.
                if (arr[i] >second&&arr[i]< largest) { // provide condition arr[i] =50 is greater than second
                    // and arr[i] 50 is small than largest num
                    second = arr[i];  // print the second largest num which is small than arr[i] 50.
                }
            }


            System.out.println("Largest: " + largest);
            System.out.println("Second Largest: " + second);
        }
    }


/*
first we create an array and initialize 2 variables largest and second largest.

*/