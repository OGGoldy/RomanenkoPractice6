import java.util.Scanner;

public class Romanenko2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть кількість кутів (n >= 3): ");
        int n = sc.nextInt();
        if (n < 3) {
            System.out.println("Багатокутник повинен мати принаймні 3 кути.");
            return;
        }

        double[] angles = new double[n];
        System.out.println("Введіть " + n + " кутів у градусах:");
        double sum = 0;
        for (int i = 0; i < n; i++) {
            angles[i] = sc.nextDouble();
            sum += angles[i];
        }

        double required = 180.0 * (n - 2);
        System.out.printf("Сума введених кутів = %.2f. Очікувана сума = %.2f.%n", sum, required);

        // Невелика допускова похибка для дійсних чисел
        if (Math.abs(sum - required) < 1e-6) {
            System.out.println("Так, багатокутник з такими кутами МОЖЕ існувати.");
        } else {
            System.out.println("Ні, багатокутник з такими кутами НЕ може існувати.");
        }
    }
}
