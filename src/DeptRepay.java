import java.util.Scanner;
public class DeptRepay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double principal=sc.nextDouble();
        double rate=sc.nextDouble();
        double time=sc.nextDouble();
        double interest=(principal * rate*time);
        double total=principal + interest;
        double discount=interest*0.02;
        double finaltotal=total-discount;
        System.out.println("interest="+interest);
        System.out.println("total="+total);
        System.out.println("discount="+discount);
        System.out.println("finaltotal="+finaltotal);
    }
}
