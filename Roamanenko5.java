import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Roamanenko5 {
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
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(101) - 50;
        System.out.println("Згенерований масив: " + Arrays.toString(a));

        System.out.print("Перевірити на (1) зростання або (2) спадання? Введіть 1 або 2: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            boolean nonDecreasing = true;
            for (int i = 1; i < n; i++) {
                if (a[i] < a[i-1]) { nonDecreasing = false; break; }
            }
            System.out.println(nonDecreasing ? "Масив неспадний (зростає або рівний)." : "Масив НЕ зростає.");
        } else if (choice == 2) {
            boolean nonIncreasing = true;
            for (int i = 1; i < n; i++) {
                if (a[i] > a[i-1]) { nonIncreasing = false; break; }
            }
            System.out.println(nonIncreasing ? "Масив неспадний вниз (спадає або рівний)." : "Масив НЕ спадає.");
        } else {
            System.out.println("Невірний вибір.");
        }
    }
}
