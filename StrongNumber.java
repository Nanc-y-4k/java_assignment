import java.util.Scanner;

public class StrongNumber {
    public static int factorial(int n) {
        int fact = 1;
        for(int i=1;i<=n;i++) fact *= i;
        return fact;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int sum = 0, temp = num;
        while(temp != 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }
        System.out.println(sum == num ? "Strong" : "Not Strong");
    }
}

