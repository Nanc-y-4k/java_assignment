import java.util.Scanner;

public class PythagoreanTriplets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter limit: ");
        int limit = sc.nextInt();
        System.out.println("Pythagorean Triplets:");
        for(int a=1; a<limit; a++) {
            for(int b=a; b<limit; b++) {
                int cSquare = a*a + b*b;
                int c = (int)Math.sqrt(cSquare);
                if(c*c == cSquare && c < limit) {
                    System.out.println(a + ", " + b + ", " + c);
                }
            }
        }
    }
}
