import java.util.Scanner;

/**
 * Evaluates postfix expressions using a stack.
 *
 * @author Kyra Plagainos
 * @version 12/9/2026
 */
public class PostFixCalculator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String askUser = "Enter a postfix expression or DONE to end: ";

        System.out.print(askUser);
        String line = in.nextLine();

        while (!line.equalsIgnoreCase("done"))
        {
            Stack<Double> stack = new Stack<Double>();
            String[] tokens = line.split(" ");

            for (int i = 0; i < tokens.length; i++)
            {
                String token = tokens[i];

                if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/"))
                {
                    double second = stack.pop();
                    double first = stack.pop();
                    double result = 0;

                    if (token.equals("+"))
                    {
                        result = first + second;
                    }
                    else if (token.equals("-"))
                    {
                        result = first - second;
                    }
                    else if (token.equals("*"))
                    {
                        result = first * second;
                    }
                    else
                    {
                        result = first / second;
                    }

                    stack.push(result);
                }
                else
                {
                    stack.push(Double.parseDouble(token));
                }
            }

            double ans = stack.pop();

            System.out.println();
            System.out.println("The expression " + line + " evaluates to " + ans + ".");
            System.out.println();
            System.out.print("Press Enter to continue");
            in.nextLine();
            System.out.print('\f');

            System.out.print(askUser);
            line = in.nextLine();
        }
    }
}