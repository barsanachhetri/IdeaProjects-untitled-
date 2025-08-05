import java.util.Scanner;

public class stock {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  a previous stock prize");
             float prev=sc.nextFloat();
        System.out.println("enter the current stock prize");
        float curr=sc.nextFloat();
        double change=((curr-prev)/prev)*100;

             if(change>10){
                 System.out.println("buy");
             }
             else if (change>=5.0) {
                 System.out.println("hold");
             }
             else if(change<-5.0){
                 System.out.println("sell");
             }
             else{
                 System.out.println("hold");
             }

    }
}
