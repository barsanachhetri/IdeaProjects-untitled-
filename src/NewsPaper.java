import java.util.Scanner;

public class NewsPaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w= sc.nextInt();
        int x=sc.nextInt();
        int y=sc.nextInt();
        int news=(w*x-100)-(w*y);
        System.out.println(news);

    }
}
