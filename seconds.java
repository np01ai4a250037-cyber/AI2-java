 
import java.util.Scanner;

/**
 * Write a description of class seconds here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class seconds
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of seconds");
        int seconds = sc.nextInt();
        float minutes = (float)(seconds/60f);
        float hours = (float)(seconds/3600f);
        System.out.println("Hours:"+hours);
        System.out.println("Minutes:"+minutes);
    }
}
