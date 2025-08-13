import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        int n = sc.nextInt();
        int count = 0;
        if (n > 1) {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                System.out.print(n + " is a Prime number.");
            } else {
                System.out.print(n + " is not a Prime Number.");
            }
        } else {
            System.out.println(n + " is not a Prime Number.");
        }
        sc.close();
    }
}
