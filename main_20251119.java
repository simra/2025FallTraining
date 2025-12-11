import java.util.Scanner;
import java.util.Random;


class Main_20251119 {
    
    private static int xTimesY(int x , int y) {
        return x * y;
    }

    private static void printTimestable(int f) {
        int g = 0;
        //for (int g=0; g<=12; g++) {
        for (;;) {
            System.out.println(f+"x"+g+" = "+xTimesY(g, f));
            g++;
            if (! (g<=12)) {
                break;
            }
        }
    }

    public static void old_main2(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        Random myRNG = new Random();

        // Review loops
        // while loop count to ten
        int i = 1;
        while (i<=10) {
            System.out.println(i);
            i++;
        }

        // print the timestables for 7. 7x1 = ? 7x2 = ? ... 7x12 = ?
        printTimestable(7);
        // add user input
        //System.out.println("Enter a value: ");
        //int g = myScanner.nextInt();
        //printTimestable(g);

        // Random number generation
        // print ten random numbers between 0 and 100
        for (i=0; i<100; i++) {
            System.out.println(myRNG.nextInt(10,20));
        }



        // number guessing game
        // the computer chooses a random number between 1 and 10?
        // the user guesses.  If they're correct print "you guessed it", otherwise print "that's wrong" 
        // and let them keep guessing.
        // 1. create a variable and initialize with a random number (later we'll compare with the user's guess)
        // 2. ...
        /*int answer = myRNG.nextInt(1,11);
        while (true) {
            System.out.print("Enter your guess: ");
            int userGuess = myScanner.nextInt();
            if (userGuess == answer) {
                System.out.println("You guessed right!");
                break;
            } else if (userGuess<answer) {
                System.out.println("Too low.");
            } else {
                System.out.println("Too high");
            }

        }*/

        // intro to arrays?
        // make an array of ten integers, populate with the numbers 0 to 9.
        int[] myArray = new int[10];
        for (i = 0; i<myArray.length; i++) {
            myArray[i] = 2*(i+1);
        }
        printArray(myArray);
        System.out.println("Again:");
        printArray(myArray);
        
        System.out.println("*************");
        // populate an array with 10 random numbers from 1 to 100
        for (i = 0; i<myArray.length; i++) {
            myArray[i] = myRNG.nextInt(1, 101);
        }
        printArray(myArray);

        // find the maximum value in myArray. Print the value and its location <--> index.
        // 1. remember the largest value so far
        // 2. iterate through the array positions
        // 3. test whether the value at the current position is larger than the largest so far - if so update the largest
        //int largest_value = 0;
        // also find the minimum value and the average value
        
        int largest_index = 0;
        for (i=0; i<myArray.length; i++) {
            // the value at position i is myArray[i]
            if (myArray[i]>myArray[largest_index]) {
                //largest_value = myArray[i];
                largest_index = i;
            }
        }
        System.out.println("The largest is " + myArray[largest_index] + " at position " + largest_index);

        // more problems: 
        // // 1. swap the first and last element of the array and print it out.
        // reverse the array

        

    }

    public static void printArray(int[] a) {
        for (int i=0; i<a.length; i++) {
            System.out.println("a[" + i + "] = " + a[i]);
        }
    }
}