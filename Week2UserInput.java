import java.util.Scanner;
/**
 * Write a description of class Week2UserInput here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Week2UserInput
{
    //single line comment
    /*
     * Multiline comment
     */
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int firstNumber =  sc.nextInt();
        System.out.println("Enter the second number");
        int secondNumber = sc.nextInt();
        int sum = firstNumber + secondNumber;
        System.out.println("The sum is" +" "+ sum);
        int bigger = (firstNumber > secondNumber)?firstNumber:secondNumber;
        System.out.println("Greatest number is" +" "+ bigger);
    }
}