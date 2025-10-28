import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите задание (1, 2 или 3): ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                TwoNumbers.run();
                break;
            case 2:
                StringsEquals.run();
                break;
            case 3:
                EvenNumbers.run();
                break;
            default:
                System.out.println("Нет такого задания!");
        }
    }
}
