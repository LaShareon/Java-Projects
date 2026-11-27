package Programming1;

import java.util.Scanner;
import java.util.*;

public class Utilities {


public static void main(String[] args)
{

        Scanner in = new Scanner(System.in);
        //Program 1
        System.out.println("~~~~~~~~~~~~~~~~~~~~ Program 1 ~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Enter an integer or 0 to quit:");
        int N = 1;
        int A=0,B=0,C=0,D=0;
        while (N != 0)
        {
            N = in.nextInt();
            if (N != 0)
            {
                System.out.println("Here are 4 random numbers that add up to: " + N);
                A=0; B=0; C=0; D=0;
                while (A + B + C + D != N)
                {
                    A = (int) (Math.random() * N) + 1;
                    B = (int) (Math.random() * N) + 1;
                    C = (int) (Math.random() * N) + 1;
                    D = (int) (Math.random() * N) + 1;
                }
                System.out.println("Your numbers: " + A + ", " + B + ", " + C + ", " + D);
                System.out.println("\nEnter another integer or 0 to quit:");
            }
        }
        //Program 2
        System.out.println("\n~~~~~~~~~~~~~~~~~~~~ Program 2 ~~~~~~~~~~~~~~~~~~~~");
        System.out.println("3,1,5 = " + SameDifferent(3,1,5));
        System.out.println("2,0,2 = " + SameDifferent(2,0,2));
        System.out.println("5,5,5 = " + SameDifferent(5,5,5));
        System.out.println("8,9,2,4 = " + SameDifferent(8,9,2,4));
        System.out.println("7,7,1,7 = " + SameDifferent(7,7,1,7));
        System.out.println("4,4,4,4 = " + SameDifferent(4,4,4,4));

        //Program 3
        System.out.println("\n~~~~~~~~~~~~~~~~~~~~ Program 3 ~~~~~~~~~~~~~~~~~~~~");
        Student S1 = new Student("Gonzalez", "Juan", 19, 3.8);
        Student S2 = new Student("Brown", "Leanne", 20, 3.4);
        Student S3 = new Student("Kumar", "Raj", 20, 3.5);
        Student S4 = new Student("Tucker", "Alexa", 21, 3.9);
        System.out.println("Average Age: " + (S1.Age + S2.Age + S3.Age + S4.Age)/ 4);
        System.out.println("Average Gpa: " + (S1.GPA + S2.GPA + S3.GPA + S4.GPA)/ 4);
        // calculate and output average Age and average GPA
        // S1.Age  S1.GPA

    } //end main

    static  String SameDifferent(int A, int B, int C)
    {
        if (A == B && B == C)
            return "same";
        else if (A == B || B == C || A == C)
            return "similar";
        else
            return "different";
    }

    static String SameDifferent (int A, int B, int C, int D)
    {
        if (A == B && B == C && C == D)
            return "same";
        else if (A == B || B == C || A == C || A == D || B == D || C == D)
            return "similar";
        else
            return "different";
    }
} //end class

class Student
{
    String LastName, FirstName;
    int Age;
    double GPA;
    Student (String theLastName, String theFirstName, int theAge, double theGPA) // constructor method
    {
        LastName = theLastName; FirstName = theFirstName; Age = theAge; GPA = theGPA;
    }
}
