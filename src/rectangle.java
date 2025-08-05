import java.util.Scanner;

public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the lenth");
        int len= sc.nextInt();
        System.out.println("enter the breath");
        int breath=sc.nextInt();
        int area = len*breath;
        int perimeter= 2*(len+breath);
        System.out.println( "area="+area);
        System.out.println(perimeter+" perimeter");


    }
}
