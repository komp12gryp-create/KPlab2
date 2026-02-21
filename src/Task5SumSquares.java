import java.util.Scanner;

public final class Task5SumSquares {
    private Task5SumSquares() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 5: Обчислити суму квадратів чисел від 1 до n.");
        int n = Main.readPositiveInt(scanner, "Введіть n (n > 0): ");

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += (long) i * i;
        }

        System.out.println("Сума квадратів від 1 до " + n + " дорівнює: " + sum);
    }
}
