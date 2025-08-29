import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N terms: ");
        int N = sc.nextInt();
        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");
        for(int i=3; i<=N; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
    }
}
