package Programming1;

import java.util.Scanner;

public class Recursions {

    static long Recursions = 0;
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("~~~~~~~~~~~~~Program 1 ~~~~~~~~~~~~~~");
        System.out.print("How many bunnies are in the line? ");
        int n = in.nextInt();
        System.out.println("Number of bunny ears = " + BunnyEars (n));
        System.out.println("~~~~~~~~~~~~~Program 2 ~~~~~~~~~~~~~~");
        System.out.print("Enter an integer to sum the digits: ");
        n = in.nextInt();
        System.out.println("Sum of digits = " + SumDigits(n));
        System.out.println("~~~~~~~~~~~~~Program 3 ~~~~~~~~~~~~~~");
        System.out.print("Enter a string to reverse: ");
        in.nextLine(); //consume the leftover newline
        String S = in.nextLine();
        System.out.println("In reverse = " + RevString(S));
        System.out.println("~~~~~~~~~~~~~Program 4 ~~~~~~~~~~~~~~");
        System.out.println("What Fibonnaci number do you want? ");
        int N = in.nextInt();
        long startTime = System.nanoTime();
        long answer = Fib(N);
        long endTime = System.nanoTime();
        System.out.println( "Fibonacci# = " + Fib (N));
        System.out.println( "Recursions = " + Recursions);
        System.out.println("Seconds used = " + (double)((endTime - startTime)/1000000000.0));
    }

    static long Fib(int n)
    {
        Recursions ++;
        if (n == 1 || n == 2)
            return  1;
        return Fib (n-1) + Fib (n-2); //recurse
    }

    static String RevString(String S)
    {
        if (S.length() == 0) // base case ends recursion
            return "";
        //return Last character of S and recurse with remainder
        return S.substring(S.length() - 1) + RevString(S.substring(0, S.length()-1));
    }

    static int SumDigits(int n)
    {
        if (n == 0)
            return 0;
        //return last digit and recurse with remaining digits
        return n%10 + SumDigits(n/10);
    }

    static int BunnyEars(int n)
    {
        if (n == 0) //basecase
            return 0;
        if (n % 10 == 0) //10, 20, 30 have 4 ears
            return 4 + BunnyEars(n-1);
        //add exceptions here
        if (n%10 == 5) // 5, 10, 15, 25, 35 1 ear
            return 1 + BunnyEars(n-1);
        if (n%2 == 0) // even number so 2 BunnyEars
            return 2 + BunnyEars(n-1);
        else    // odd number so 3 BunnyEars
            return 3 + BunnyEars(n-1);
    }
}
