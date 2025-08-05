import java.util.Scanner;

public class MinimumTimeTravel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        double v1=sc.nextDouble();
        double v2=sc.nextInt();
        double stairTime=(Math.sqrt(2)*n)/v1;
        double elevator=2.0*n/v2;
        if(elevator<stairTime)
        {
            System.out.println("ele");
        }
        else{
            System.out.println("stair");

        }
    }
}
