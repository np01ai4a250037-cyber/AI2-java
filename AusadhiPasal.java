import java.util.Scanner;
/**
 * Write a description of class AusadhiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AusadhiPasal
{   
    public static void main(String[]arg){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter name of medicine you want to buy:");
    String name = sc.nextLine();
    System.out.println("Enter the number of stock of medicine you want to buy:");
    int stock = sc.nextInt();
    sc.nextLine();
    float price = 56.05f;
    System.out.println("The price per tablet in Nepali rs is" +" "+ price);
    System.out.println("Enter name of medicine you want to buy:");
    String name2 = sc.nextLine();
    if (!name2.equals(name)){
        System.out.println("Medicine not available");
    }
    else{
    System.out.println("Enter the stock of medicine you want to buy:");
    int stock2 = sc.nextInt();
    if (stock2 > stock){
        System.out.println("Stock not available. Too many stocks requested for");

    }
    else{
    float total_price_paid = price * stock2;
    System.out.println("Total price paid" + " " + total_price_paid);
    System.out.println("Remaining stocks = " +" "+ (stock - stock2));
    }
}
}
}