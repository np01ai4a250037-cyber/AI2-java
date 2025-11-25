 
import java.util.Scanner;

/**
 * Write a description of class HOURSMINS here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class days
{
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of days");
        int days = sc.nextInt();
        int year = (days/365);
        int month = (days%365)/30;
        int day = (days%365)%30;
        System.out.println(year);
        System.out.println(month);
        System.out.println(day);
    }
}
