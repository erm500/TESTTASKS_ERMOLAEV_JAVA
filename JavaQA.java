import java.util.InputMismatchException;
import java.util.Scanner;

public class JavaQA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Задача 1: Операции с числами
        System.out.println("=== ЗАДАНИЕ 1 ===");
        int a = 0, b = 0;
        boolean validInput = false;
        
        // Ввод первого числа с проверкой
        while (!validInput) {
            try {
                System.out.print("Введите первое целое число (a): ");
                a = scanner.nextInt();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Введено не целое число. Пожалуйста, попробуйте снова.");
                scanner.next(); // Очистка неверного ввода
            }
        }
        
        validInput = false;
        // Ввод второго числа с проверкой
        while (!validInput) {
            try {
                System.out.print("Введите второе целое число (b): ");
                b = scanner.nextInt();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Введено не целое число. Пожалуйста, попробуйте снова.");
                scanner.next(); // Очистка неверного ввода
            }
        }
        
        // Сравнение чисел
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }
        
        // Арифметические операции
        System.out.println("Сложение: " + a + " + " + b + " = " + (a + b));
        System.out.println("Вычитание: " + a + " - " + b + " = " + (a - b));
        System.out.println("Умножение: " + a + " * " + b + " = " + (a * b));
        
        // Проверка деления на ноль
        if (b != 0) {
            System.out.println("Деление: " + a + " / " + b + " = " + ((double) a / b));
        } else {
            System.out.println("Деление: Невозможно разделить на ноль (b = 0)");
        }
        
        // Задача 2: Сравнение строк
        System.out.println("\n=== ЗАДАНИЕ 2 ===");
        scanner.nextLine(); // Очистка буфера после nextInt()
        
        System.out.print("Введите первую строку (a): ");
        String str1 = scanner.nextLine();
        
        System.out.print("Введите вторую строку (b): ");
        String str2 = scanner.nextLine();
        
        // Проверка на null и пустые строки
        if (str1 == null) str1 = "";
        if (str2 == null) str2 = "";
        
        if (str1.equals(str2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
        
        // Задача 3: Четные числа в массиве
        System.out.println("\n=== ЗАДАНИЕ 3 ===");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("Четные числа из массива: ");
        
        boolean foundEven = false;
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
                foundEven = true;
            }
        }
        
        if (!foundEven) {
            System.out.println("В массиве нет четных чисел");
        } else {
            System.out.println(); // Переход на новую строку
        }
        
        scanner.close();
    }
}