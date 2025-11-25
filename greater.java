 
import java.util.Scanner;

/**
 * Write a description of class greater here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class greater
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int num1 = sc.nextInt();
        System.out.println("Enter second number");
        int num2 = sc.nextInt();
        System.out.println("Enter third number");
        int num3 = sc.nextInt();
        if (num1 > num2 && num1 >  num3){
            System.out.print("Num1 is greatest" + "\n");
        }
        else if(num2 > num1 && num2 > num3){
            System.out.println("Num2 is greatest");
        }
        else if(num3 > num1 && num3 > num2){
            System.out.println("Num3 is greatest");
        }
        else{
            System.out.println("All numbers are equal");
        }
    }
}
