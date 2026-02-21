import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== LAB 2 =====");
            System.out.println("1 - Завдання 1 (x > 10 -> x - 10, if)");
            System.out.println("2 - Завдання 2 (перевірка рівності двох чисел, if/else)");
            System.out.println("3 - Завдання 3 (код помилки 1-3, switch)");
            System.out.println("4 - Завдання 4 (мінімум з a та b, тернарний оператор)");
            System.out.println("5 - Завдання 5 (сума квадратів від 1 до n, for)");
            System.out.println("6 - Завдання 6 (усі числа 1..n, крім кратних 3, for/continue)");
            System.out.println("0 - Вихід");

            choice = readIntInRange(scanner, "Введіть номер завдання: ", 0, 6);
            System.out.println();

            switch (choice) {
                case 1:
                    Task1XMinus10.run(scanner);
                    break;
                case 2:
                    Task2EqualsTwoNumbers.run(scanner);
                    break;
                case 3:
                    Task3ErrorCodeSwitch.run(scanner);
                    break;
                case 4:
                    Task4MinTernary.run(scanner);
                    break;
                case 5:
                    Task5SumSquares.run(scanner);
                    break;
                case 6:
                    Task6ExcludeMultiplesOf3.run(scanner);
                    break;
                case 0:
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println("Помилка: некоректний пункт меню.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Помилка: введіть ціле число.");
            scanner.next();
        }
    }

    public static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value <= 0) {
                System.out.println("Помилка: число має бути додатнім (n > 0).");
                continue;
            }
            return value;
        }
    }

    public static int readIntInRange(Scanner scanner, String prompt, int minInclusive, int maxInclusive) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value < minInclusive || value > maxInclusive) {
                System.out.printf("Помилка: введіть число в діапазоні [%d..%d].%n", minInclusive, maxInclusive);
                continue;
            }
            return value;
        }
    }

    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String token = scanner.next();
            try {
                return Double.parseDouble(token.replace(',', '.'));
            } catch (NumberFormatException ex) {
                System.out.println("Помилка: введіть дійсне число.");
            }
        }
    }
}
