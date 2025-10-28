import java.util.Scanner;

public class TwoNumbers {
    public static void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число a: ");
        int a = scanner.nextInt();

        System.out.print("Введите число b: ");
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        if (b != 0) {
            System.out.println("Деление: " + ((double) a / b));
        } else {
            System.out.println("Деление: невозможно (деление на ноль)");
        }
        System.out.println("Умножение: " + (a * b));
    }
}
