import java.util.Scanner;

public final class Task4MinTernary {
    private Task4MinTernary() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 4: Дано a, b. Вивести мінімальне (тернарний оператор).");
        double a = Main.readDouble(scanner, "Введіть a: ");
        double b = Main.readDouble(scanner, "Введіть b: ");

        double min = (a < b) ? a : b;
        System.out.println("Мінімальне значення: " + min);
    }
}
