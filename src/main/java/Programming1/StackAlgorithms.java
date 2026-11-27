package Programming1;

import java.util.Scanner;
import java.util.Stack;

public class StackAlgorithms {

    static String Red = "\033[31;1m";
    static String Blue = "\033[38;5;117m";
    static String Yellow = "\033[33;1m";
    static String Green = "\033[32;1m";
    static String Pink = "\033[38;5;213m";
    static String Default = "\033[0m";

    public static void main(String[] args)
    {
        Scanner in = new Scanner (System.in);
        String input = " ";

        //PART 1 - PARENTHESIS
        while (!input.equals(""))
        {
            System.out.println (Blue + "Enter a series of ( [ { } ] ) to see if balanced: " + Default);
            input = in.nextLine();
            if (balanced(input))
                System.out.println(Green + "Your input is balanced" + Default);
            else
                System.out.println(Red + "Your input is not balanced" + Default);
        }
        //PART 2 - EQUATION
        input = " ";
        while (!input.equals("")) // loop unti empty string
        {
            System.out.println (Pink + " Enter a equation to evaluate: " + Default);
            input = in.nextLine();
            System.out.println(Yellow + "The answer is " + evaluate(input) + Default);
        }  //end main
    }
    //Part 1 - Parenthesis
    static boolean balanced(String input)
    {
        Stack<Character> mystack = new Stack <Character>();
        for (int i=0; i<input.length(); i++) // step through each character of input string
        {
            if (input.charAt(i) == '(' || input.charAt(i) == '[' || input.charAt(i) == '{')
                mystack.push(input.charAt(i));
            else if (input.charAt(i) == ')')
            {
                if (mystack.isEmpty())
                    return false;
                if (mystack.pop() != '(' )
                    return false;
            }

            else if (input.charAt(i) == ']')
            {
                if (mystack.isEmpty())
                    return false;
                if (mystack.pop() != '[')
                    return false;
            }

            else if (input.charAt(i) == '}')
            {
                if (mystack.isEmpty())
                    return false;
                if (mystack.pop() != '{')
                    return false;
            }
        }
        // finished stepping through each  charcter of input string
        if (mystack.isEmpty())
            return true;
        else
            return false;
    }
    // Part2 Equation Method Below
    static double evaluate(String input)
    {
        Stack<Double> operand = new Stack <Double>();
        Stack<Character> operator = new Stack<Character>();
        for (int i=0; i<input.length(); i++) //step through each character of input string
        {
            if (input.charAt(i) >= '0' && input.charAt(i) <= '9')
            {
                double d = Character.getNumericValue(input.charAt(i));
                operand.push(d);
            }
            else if (input.charAt(i) == '+' || input.charAt(i) == '-' ||
                    input.charAt(i) == '*' || input.charAt(i) == '/' ||
                    input.charAt(i) == '(')
                operator.push(input.charAt(i));
            else if (input.charAt(i) == ')')
            {
                while (!operator.isEmpty() && operator.peek() != '(')
                {
                    char o = operator.pop();
                    double op1 = operand.pop();
                    double op2 = operand.pop();
                    if (o == '+')
                        operand.push(op2 + op1);
                    else if (o == '/')
                        operand.push(op2 / op1);
                    else if (o == '*')
                        operand.push(op2 * op1);
                    else if (o == '-')
                        operand.push(op2 - op1);
                }
                if (!operator.isEmpty())
                    operator.pop();
            }
        } // end step through each token of input string
        while (!operator.isEmpty()) // step through operator stack until empty
        {
            char o = operator.pop();
            double op1 = operand.pop();
            double op2 = operand.pop();
            if (o == '+')
                operand.push(op2 + op1);
            else if (o == '/')
                operand.push(op2 / op1);
            else if (o == '*')
                operand.push(op2 * op1);
            else if (o == '-')
                operand.push(op2 - op1);
        }
        return operand.pop();
    }


}
