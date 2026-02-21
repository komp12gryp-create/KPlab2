import java.util.Scanner;

public final class Task2EqualsTwoNumbers {
    private Task2EqualsTwoNumbers() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 2: Дано два числа. Перевірити, чи рівні.");
        int a = Main.readInt(scanner, "Введіть перше число: ");
        int b = Main.readInt(scanner, "Введіть друге число: ");

        if (a == b) {
            System.out.println("Числа рівні.");
        } else {
            System.out.println("Числа не рівні.");
        }
    }
}
