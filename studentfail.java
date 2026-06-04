package day2;
import java.util.Scanner;
public class studentfail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double average = (m1 + m2 + m3) / 3.0;

        if (m1 >= 35 && m2 >= 35 && m3 >= 35 && average >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
    

