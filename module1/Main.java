import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Задание 1
        System.out.println("Fall seven times");
        System.out.println("and");
        System.out.println("stand up eight");

        // Задание 2
        System.out.println("Введите два числа:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        System.out.println("Произведение: " + (a * b));

        // Задание 3
        System.out.println("Введите четырёхзначное число:");
        int num = sc.nextInt();
        int d1 = num / 1000;
        int d2 = (num / 100) % 10;
        int d3 = (num / 10) % 10;
        int d4 = num % 10;
        System.out.println("Перевёрнутое: " + d4 + d3 + d2 + d1);

        // Задание 4
        System.out.println("Введите количество часов:");
        int h = sc.nextInt();
        if (h >= 0 && h < 6) System.out.println("Good Night");
        else if (h >= 6 && h < 13) System.out.println("Good Morning");
        else if (h >= 13 && h < 17) System.out.println("Good Day");
        else if ((h >= 17 && h < 24) || h == 0) System.out.println("Good Evening");
        else System.out.println("Ошибка");

        // Задание 5
        System.out.println("Введите шестизначное число:");
        int ticket = sc.nextInt();
        if (ticket < 100000 || ticket > 999999) {
            System.out.println("Ошибка: не шестизначное");
        } else {
            int left = ticket / 1000;
            int right = ticket % 1000;
            int s1 = (left / 100) + (left / 10 % 10) + (left % 10);
            int s2 = (right / 100) + (right / 10 % 10) + (right % 10);
            System.out.println(s1 == s2 ? "Счастливое" : "Несчастливое");
        }

        // Задание 6
        System.out.println("Введите число от 1 до 100:");
        int f = sc.nextInt();
        if (f < 1 || f > 100) System.out.println("Ошибка");
        else if (f % 3 == 0 && f % 5 == 0) System.out.println("Fizz Buzz");
        else if (f % 3 == 0) System.out.println("Fizz");
        else if (f % 5 == 0) System.out.println("Buzz");
        else System.out.println(f);

        // Задание 7
        System.out.println("Введите число для факториала:");
        int n = sc.nextInt();
        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Факториал: " + fact);

        // Задание 8
        System.out.println("Введите диапазон (начало и конец):");
        int start = sc.nextInt();
        int end = sc.nextInt();
        System.out.print("Простые числа: ");
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
        System.out.println();

        // Задание 9
        System.out.println("Введите размер массива:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Введите элементы:");
        int sum = 0;
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + (double) sum / size);
        System.out.print("Элементы: ");
        for (int i = 0; i < size; i++) System.out.print(arr[i] + " ");
        System.out.println();

        // Задание 10
        System.out.println("Введите число для поиска:");
        int target = sc.nextInt();
        int count = 0;
        for (int i = 0; i < size; i++) if (arr[i] == target) count++;
        System.out.println("Встречается раз: " + count);

        // Задание 11
        System.out.println("Сумма диапазона 1..10 = " + sumRange(1, 10));

        // Задание 12
        long[] facts = factorials(arr);
        System.out.print("Факториалы элементов: ");
        for (int i = 0; i < facts.length; i++) System.out.print(facts[i] + " ");
        System.out.println();
    }

    static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }

    static int sumRange(int from, int to) {
        int s = 0;
        for (int i = from; i <= to; i++) s += i;
        return s;
    }

    static long[] factorials(int[] arr) {
        long[] res = new long[arr.length];
        for (int i = 0; i < arr.length; i++) {
            long f = 1;
            for (int j = 1; j <= arr[i]; j++) f *= j;
            res[i] = f;
        }
        return res;
    }
}