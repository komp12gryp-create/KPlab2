import java.util.Scanner;

public final class Task3ErrorCodeSwitch {
    private Task3ErrorCodeSwitch() {
    }

    public static void run(Scanner scanner) {
        System.out.println("Завдання 3: Дано код помилки (1-3). Вивести повідомлення (switch).");
        int code = Main.readIntInRange(scanner, "Введіть код помилки (1-3): ", 1, 3);

        switch (code) {
            case 1:
                System.out.println("Помилка 1: Невірний формат введених даних.");
                break;
            case 2:
                System.out.println("Помилка 2: Значення виходить за допустимі межі.");
                break;
            case 3:
                System.out.println("Помилка 3: Ділення на нуль.");
                break;
            default:
                System.out.println("Невідомий код помилки.");
                break;
        }
    }
}
