package cf;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int ans = 0;
        int y = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (i == k-1) {
                y = x;
            }
            if (i < k && x > 0) {
                ans++;
            }
            if (y == x && i != k-1 && x > 0) {
                ans++;
            }
        }
        System.out.println(ans);
    }
}
