 
import java.util.Scanner;

/**
 * Write a description of class HOURSMINS here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HOURSMINS
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of seconds");
        int seconds = sc.nextInt();
        int hours = (seconds/3600);
        int minutes = (seconds%3600)/60;
        int secs = seconds % 60;
        System.out.println(hours);
        System.out.println(minutes);
        System.out.println(secs);
    }
}
