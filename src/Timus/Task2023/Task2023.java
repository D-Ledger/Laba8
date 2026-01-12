package Timus.Task2023;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Task2023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        Map<String, Integer> cabinet = new HashMap<>();

        String[] left = {
                "Alice", "Ariel", "Aurora",
                "Phil", "Peter", "Olaf",
                "Phoebus", "Ralph", "Robin"
        };

        String[] middle = {
                "Bambi", "Belle", "Bolt",
                "Mulan", "Mowgli", "Mickey",
                "Silver", "Simba", "Stitch"
        };

        String[] right = {
                "Dumbo", "Genie", "Jiminy",
                "Kuzko", "Kida", "Kenai",
                "Tarzan", "Tiana", "Winnie"
        };

        for (String name : left) cabinet.put(name, 0);
        for (String name : middle) cabinet.put(name, 1);
        for (String name : right) cabinet.put(name, 2);

        int current = 0;
        int steps = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine().trim();
            int target = cabinet.get(name);
            steps += Math.abs(current - target);
            current = target;
        }

        System.out.println(steps);
    }
}
