 
import java.util.Scanner;

/**
 * Write a description of class MathOperations here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathOperations
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter grade:");
        int grade = sc.nextInt();
        System.out.println((grade>40)?"Pass":"Fail");        
    }
}
