import java.util.Scanner;

public final class Task1XMinus10 {
    private Task1XMinus10() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 1: Дано x. Якщо x > 10, обчислити x - 10.");
        double x = Main.readDouble(scanner, "Введіть x: ");

        if (x > 10) {
            double y = x - 10;
            System.out.println("Результат: " + y);
        } else {
            System.out.println("Умова x > 10 не виконується.");
        }
    }
}
