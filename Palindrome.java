import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int reversed = 0, temp = num;
        while(temp != 0) {
            int digit = temp % 10;
            reversed = reversed*10 + digit;
            temp /= 10;
        }
        if(reversed == num) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}
