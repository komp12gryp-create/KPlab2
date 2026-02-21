import java.util.Scanner;

public final class Task6ExcludeMultiplesOf3 {
    private Task6ExcludeMultiplesOf3() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 6: Вивести всі числа, крім кратних 3 (for, continue).");
        int n = Main.readPositiveInt(scanner, "Введіть n (n > 0): ");

        StringBuilder out = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                continue;
            }
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(i);
        }

        System.out.println("Числа від 1 до " + n + ", крім кратних 3:");
        System.out.println(out);
    }
}
