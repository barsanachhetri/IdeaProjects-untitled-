import java.util.Scanner;
public class WaterBill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int liters=sc.nextInt();
        double bill=0.0;
        if(liters<=100){
            bill=liters*2.0;
        }
        else if(liters<=500){
            bill=100*2.0+(liters-100)*1.5;
        }
        else{
            bill=100*2.0+400*1.5+(liters-500)*1.0;
        }
        System.out.println(bill);

    }
}
