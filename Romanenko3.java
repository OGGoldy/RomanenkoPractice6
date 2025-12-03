import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Romanenko3 {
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
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(101) - 50; // -50..50

        System.out.println("Початковий масив: " + Arrays.toString(a));

        System.out.print("Введіть значення, яке треба знайти: ");
        int find = sc.nextInt();
        System.out.print("Введіть значення-замінник: ");
        int replace = sc.nextInt();

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == find) {
                a[i] = replace;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Значення " + find + " не знайдено в масиві.");
        } else {
            System.out.println("Знайдено і замінено " + count + " елемент(ів).");
            System.out.println("Оновлений масив: " + Arrays.toString(a));
        }
    }
}
