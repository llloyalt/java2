public class Main {
    public static void main(String[] args) {
        System.out.println("max из 3: " + maxOfThree(5, 9, 2));
        System.out.println("min из 5: " + minOfFive(5, 9, 2, 7, 1));

        Integer[] arr = {4, 8, 1, 9, 2, 7};
        System.out.println("Среднее: " + average(arr));
        System.out.println("Максимум: " + maxInArray(arr));
        System.out.println("Минимум: " + minInArray(arr));

        Integer[] sorted = sortArray(arr.clone());
        System.out.print("Отсортировано: ");
        for (int i = 0; i < sorted.length; i++) System.out.print(sorted[i] + " ");
        System.out.println();

        System.out.println("Индекс 7: " + binarySearch(sorted, 7));
    }

    // 1. max из 3
    public static <T extends Comparable<T>> T maxOfThree(T a, T b, T c) {
        T m = a;
        if (b.compareTo(m) > 0) m = b;
        if (c.compareTo(m) > 0) m = c;
        return m;
    }

    // 2. min из 5
    public static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e) {
        T m = a;
        if (b.compareTo(m) < 0) m = b;
        if (c.compareTo(m) < 0) m = c;
        if (d.compareTo(m) < 0) m = d;
        if (e.compareTo(m) < 0) m = e;
        return m;
    }

    // 3. среднее арифметическое
    public static <T extends Number> double average(T[] arr) {
        double sum = 0;
        for (int i = 0; i < arr.length; i++) sum += arr[i].doubleValue();
        return sum / arr.length;
    }

    // 4. max в массиве
    public static <T extends Comparable<T>> T maxInArray(T[] arr) {
        T m = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(m) > 0) m = arr[i];
        }
        return m;
    }

    // 5. min в массиве
    public static <T extends Comparable<T>> T minInArray(T[] arr) {
        T m = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(m) < 0) m = arr[i];
        }
        return m;
    }

    // 6. сортировка пузырьком
    public static <T extends Comparable<T>> T[] sortArray(T[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    T temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    // 7. двоичный поиск
    public static <T extends Comparable<T>> int binarySearch(T[] arr, T key) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = arr[mid].compareTo(key);
            if (cmp == 0) return mid;
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}