
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[]arg){
        var waterlevel = 950;
        System.out.println(waterlevel);
        String message = (waterlevel>=1000)?"Warning":"Status Normal";
        System.out.println(message);
    }
}