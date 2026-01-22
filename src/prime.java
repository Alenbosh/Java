import java.util.Scanner;

class Prime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice");
        int num = sc.nextInt();
        int fact = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                fact = fact + 1;
            }
        }
        if (fact == 2) {
            System.out.println("prime no.");
        } else {
            System.out.println("Not a prime no.");
        }
        sc.close();
    }
}
