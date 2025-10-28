public class EvenNumbers {
        public static void run() {
            int[] numbers = {1,2,3,4,5,6,7,8,9,10};

            System.out.println("Чётные числа в массиве:");
            for (int n : numbers) {
                if (n % 2 == 0) {
                    System.out.println(n);
                }
            }
        }
    }