import java.util.Scanner;


class Main_20251113 {
    public static void old_main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("How is the weather?");

        int x = 5;
        float y = 3.141f;
        double z = 3.141;
        char c = 'A';
        String s = "This is a string";

        System.out.println("X is " + x);
        System.out.println("Y is " + y);

        Scanner myScanner = new Scanner(System.in);
        System.out.println("What is your name?");
        //String input = myScanner.nextLine();

        //System.out.println("Hi "+input);

        // This is a single line comment

        /* 
            This is a multi-line comment
         */

        boolean xx = true;  // or false;
        boolean yy = false;
        boolean zz = true;
        boolean ww = false;
        
        // &&: AND operation: returns true if and only if both arguments are true
        System.out.println("AND");
        System.out.println(xx && yy); // false
        System.out.println(xx && zz); // true

        // ||: OR operation: returns true if any argument is true (including both)
        System.out.println("OR");
        System.out.println(xx || yy);  // true
        System.out.println(xx || zz);  // true
        System.out.println(ww || yy);  // false

        // !: NOT operator - inverts the single argument 
        System.out.println("NOT");
        System.out.println(! xx);
        System.out.println(! yy);

        // ^: XOR operator - returns true if exactly one is true
        System.out.println("XOR");
        System.out.println(xx ^ yy); // true
        System.out.println(xx ^ zz); // false

        // logical operators: < > <= >=  == != 

        int a = 5; 
        int b = 10;
        System.out.println("Logical operators");
        System.out.println(a < b);
        System.out.println(b < a);
        System.out.println("Equality");
        System.out.println(a == b);
        System.out.println(a == b-5);

        System.out.println(a = b-3); // 7
        System.out.println(a); // 7

        System.out.println("Enter two names");
        String name1 = myScanner.nextLine();
        String name2 = myScanner.nextLine();
        String name3 = name1;

        System.out.println(name1==name2);
        System.out.println(name1==name3);
        System.out.println(name1.equals(name2));

        // math operators:
        // * - multiplication
        // / - division
        // - - subtraction
        // + - addition
        // % - modulus - a % b : the remainder when a is divided by b.

        // Test for even/odd:
        System.out.println(a % 2 == 0);  // true if a is even, false if a is odd

        // Create integer variables i and j and assign them 50 and 7 respectively.
        // print the sum, product, and division of i and j
        // also print whether the square of i is greater than the cube of j.
        int i = 50;
        int j = 7;
        System.out.println(i+j);
        System.out.println(i*j);
        System.out.println(-i/j);
        System.out.println(i*i > j*j*j);

        // if (<boolean expression>) {
            // body that executes if true
        //} // optionally else if (<another boolean expression>) {
            // body that executes if first is false but second is true 
        //}  optionally else {
            // executes if neither is true
        //}

        if (name1.equals(name2)) {
            System.out.println("We have two "+ name1+"'s!");
            System.out.println("Let's get started");
        } else {
            System.out.println("Nice to meet you "+name1+ " and "+name2);
            System.out.println("See you next time");
        }

        // Gather an integer from the input using myScanner and print out "even" if it is even, otherwise print "odd".
        System.out.println("Enter an integer");
        x = myScanner.nextInt();
        //System.out.println(a % 2 == 0);  // true if a is even, false if a is odd
        if (x % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }

        String result = x%2==0 ? "even" : "odd";
        System.out.println(result);

        //System.out.println(x/0);

        // Loops 
        // while, do .. while, for loops
        // while (<boolean expr>) {
            // execute body as long as expr is true
        // }
        // Count to ten and print out the value
        i = 1;
        while (i <= 10) {
            System.out.println(i);
            i = i + 1; // i += 1; or i++;
        }
        // Count down 10 to 1
        while (i > 0) {
            System.out.println(i);
            i--;
        }

        // fizzbuzz:
        // Count from 1 to 100
        // For each value, print fizz if it's divisible by 3, buzz if it's divisible by 5, 
        // fizzbuzz if divisible by both, otherwise print the value
        // System.out.println(a % 2 == 0);  // true if a is divisible by 2, false otherwise

        // Receive an integer from the input
        // print "prime" if the integer is prime, ie it has no factors other than 1 and itself.
        // otherwise print "not prime". Challenge: in this case also print all the factors of the integer.
        
        System.out.println("Enter a value to test.");
        int value = myScanner.nextInt();
        i = 2;
        boolean isPrime = true;
        while (i<value) {
            if (value % i == 0) {
                isPrime = false;
                System.out.println(i + " is a factor.");
            }
            i++;
        }
        System.out.println(isPrime ? "prime" : "not prime");

        i = 2;
        isPrime = true;
        while (i<Math.sqrt(value)) {
            if (value % i == 0) {
                System.out.println("not prime");
                isPrime = false;
                break;
            }
            i ++;
        }
        if (isPrime) {
            System.out.println("prime");
        }

        // do .. while (expr);
        i=1;
        do {
            System.out.println(i);
            i++;
        } while (i<10);

        

        // for (<initialization>; <test>; <eval expression>) {
        //    <body>
        //}
        i = 1;
        while (i<=10) {
            System.out.println(i);
            i++;
        }

        for (i = 1; i<=10; i++) {
            System.out.println(i);
        }

        for (int k=0; k<100; k++) {

        }

        for (int k=0; k<5 && i<3; k++, i-=k) {

        }

        for (i = 1; ; i++) {
            if (i==10){
                break;
            }
        }

        i=1;
        for (;i<=10; i++) {

        }


    }
}