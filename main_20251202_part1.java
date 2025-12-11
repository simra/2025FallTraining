//import java.util.Scanner;
import java.util.Random;


class Main20251202p1 {
    
    public static void main(String[] args) {
        //Scanner myScanner = new Scanner(System.in);
        Random myRNG = new Random();

        // intro to arrays
        int[] myArray = new int[5];

        // populate an array with 10 random numbers from 1 to 100
        for (int i = 0; i<myArray.length; i++) {
            myArray[i] = myRNG.nextInt(1,101);
        }
        printArray(myArray);

        // find the maximum value in myArray. Print the value and its location <--> index.
        // 1. remember the largest value so far
        // 2. iterate through the array positions
        // 3. test whether the value at the current position is larger than the largest so far - if so update the largest
        //int largest_value = 0;
        // also find the minimum value and the average value
        
        int largest_index = 0;
        int smallest_value = 101;
        int total = 0;
        for (int i=0; i<myArray.length; i++) {
            // the value at position i is myArray[i]
            if (myArray[i]>myArray[largest_index]) {
                //largest_value = myArray[i];
                largest_index = i;
            }
            if (myArray[i]<smallest_value) {
                smallest_value = myArray[i];
            }
            total += myArray[i];
        }
        System.out.println("The largest is " + myArray[largest_index] + " at position " + largest_index);
        System.out.println("The smallest value is "+smallest_value);
        System.out.println("The average is "+ (float)total/myArray.length);

        // more problems: 
        // // 1. swap the first and last element of the array and print it out.
        int o = myArray[0];
        myArray[0] = myArray[myArray.length-1];
        myArray[myArray.length-1] = o;
        printArray(myArray);

        System.out.println("*********");
        swapValues(myArray, 0, myArray.length-1);
        printArray(myArray);

        // reverse the array

        int[][] my2DArray = new int[10][10];
        int[][][] my3DArray = new int[10][10][3];

        int[][] anotherArray = new int[10][];
        for (int i=0; i<anotherArray.length; i++) {
            anotherArray[i] = new int[i+1];
        }
        
        anotherArray[7] = new int[1000];
        

    }

    private static void swapValues(int[] a, int source, int destination) {
        int o = a[source];
        a[source] = a[destination];
        a[destination] = o;
    }

    public static void printArray(int[] a) {
        for (int i=0; i<a.length; i++) {
            System.out.println("a[" + i + "] = " + a[i]);
        }
    }
}