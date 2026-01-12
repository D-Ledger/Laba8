package Timus.Task1607;

import java.util.Scanner;

public class Task1607 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int p = a;
        int t = c;

        while (true) {
            if (t <= p) {
                System.out.println(p);
                return;
            }

            p += b;

            if (p >= t) {
                System.out.println(t);
                return;
            }

            t -= d;

            if (t <= p) {
                System.out.println(p);
                return;
            }
        }
    }
}
