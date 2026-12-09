import java.util.Scanner;

/**
 * Converts decimal integers to binary using the division method and a stack.
 *
 * @author Kyra Plagainos
 * @version 12/9/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String askUser = "Enter an integer in [0, " + Integer.MAX_VALUE + "] or done to end: ";

        System.out.print(askUser);
        String line = in.nextLine();

        while (!line.equals("done"))
        {
            int n = Integer.parseInt(line);

            Stack<Integer> stack = new Stack<Integer>();
            if (n == 0)
            {
                stack.push(0);
            }
            while (n > 0)
            {
                stack.push(n % 2);
                n = n / 2;
            }

            String biNum = "";
            while (!stack.isEmpty())
            {
                biNum = biNum + stack.pop();
            }

            System.out.println("The equivalent binary number is: " + biNum);
            System.out.print("Press Enter to continue");
            in.nextLine();
            System.out.print('\f');

            System.out.print(askUser);
            line = in.nextLine();
        }
    }
}