import java.util.Scanner;
/**
 * Write a description of class labquestion4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class labquestion4
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int firstNumber = sc.nextInt();
        System.out.println("Enter the second number");
        int secondNumber = sc.nextInt();
        int sum = firstNumber + secondNumber;
        int diff = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;
        float division =(float) firstNumber / secondNumber;
        System.out.println(sum);
        System.out.println(diff);
        System.out.println(product);
        System.out.println(division);
    }
}