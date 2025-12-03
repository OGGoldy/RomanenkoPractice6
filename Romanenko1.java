import java.util.Random;
import java.util.Scanner;

public class Romanenko1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Розмір має бути > 0");
            return;
        }

        int[] a = new int[n];
        System.out.println("Згенерований масив:");
        for (int i = 0; i < n; i++) {
            a[i] = rnd.nextInt(101) - 50; // випадкові значення від -50 до 50
            System.out.print(a[i] + (i == n-1 ? "\n" : " "));
        }

        int even = 0, odd = 0;
        for (int v : a) {
            if (v % 2 == 0) even++; else odd++;
        }

        System.out.println("Кількість парних: " + even);
        System.out.println("Кількість непарних: " + odd);
    }
}
