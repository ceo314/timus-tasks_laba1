package task_1225;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        if (n == 1) {
            System.out.println(2);
        } else if (n == 2) {
            System.out.println(2);
        } else {
            long a = 2; // F(1)
            long b = 2; // F(2)
            long c = 0;
            for (int i = 3; i <= n; i++) {
                c = a + b;
                a = b;
                b = c;
            }
            System.out.println(b);
        }
    }
}
