import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Запускаем 3 процесса
            Process notepad = Runtime.getRuntime().exec("notepad.exe");
            Process calc = Runtime.getRuntime().exec("calc.exe");
            Process paint = Runtime.getRuntime().exec("mspaint.exe");

            System.out.println("Процессы запущены:");
            System.out.println("1. Блокнот (PID: " + notepad.pid() + ")");
            System.out.println("2. Калькулятор (PID: " + calc.pid() + ")");
            System.out.println("3. Paint (PID: " + paint.pid() + ")");

            // Завершаем процессы по одному
            System.out.print("\nЗавершить Блокнот? (д/н): ");
            if (scanner.nextLine().equalsIgnoreCase("д")) {
                notepad.destroy();
                System.out.println("Блокнот завершен");
            }

            System.out.print("Завершить Калькулятор? (д/н): ");
            if (scanner.nextLine().equalsIgnoreCase("д")) {
                calc.destroy();
                System.out.println("Калькулятор завершен");
            }

            System.out.print("Завершить Paint? (д/н): ");
            if (scanner.nextLine().equalsIgnoreCase("д")) {
                paint.destroy();
                System.out.println("Paint завершен");
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        scanner.close();
    }
}