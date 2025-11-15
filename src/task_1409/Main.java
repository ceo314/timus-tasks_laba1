package task_1409;

import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int A = in.nextInt();
        int B = in.nextInt();

        int totalA = A - 1;
        int totalB = B - 1;

        out.println(totalB + " " + totalA);
        out.flush();

    }
}
