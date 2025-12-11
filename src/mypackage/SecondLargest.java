package mypackage;

import java.util.Scanner;
import java.util.Arrays;

public class SecondLargest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // take size of array
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        // create array
        int[] arr = new int[size];

        // take array input
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // sort the array
        Arrays.sort(arr);

        // display sorted array
        System.out.println("Sorted array: " + Arrays.toString(arr));

        // show second largest
        System.out.println("Second largest number = " + arr[arr.length - 2]);

        sc.close();
    }
}

