package org.example;

public class Main {
    public static void main(String[] args) {
        // 1
        printThreeWords();
        // 2
        checkSumSign();
        // 3
        printColor();
        // 4
        compareNumbers();
        // 5
        System.out.println(isSumInRange(5, 7));
        System.out.println(isSumInRange(10, 10));
        System.out.println(isSumInRange(1, 5));
        // 6
        checkPositiveNegative(5);
        checkPositiveNegative(-3);
        checkPositiveNegative(0);
        // 7
        System.out.println(isNegative(-5));
        System.out.println(isNegative(10));
        System.out.println(isNegative(0));
        // 8
        printStringMultipleTimes("Hello, World!", 3);
        // 9
        System.out.println(isLeapYear(2020));
        System.out.println(isLeapYear(1900));
        System.out.println(isLeapYear(2000));
        // 10
        int[] binaryArray = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        printArray(binaryArray);
        invertArray(binaryArray);
        printArray(binaryArray);
        // 11
        int[] hundredArray = fillArrayWithNumbers();
        for (int i = 0; i < 15; i++) {
            System.out.print(hundredArray[i] + " ");
        }
        System.out.println();
        // 12
        int[] numbers = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        printArray(numbers);
        multiplyLessThanSix(numbers);
        printArray(numbers);
        // 13
        int[][] squareMatrix = new int[5][5];
        fillDiagonalWithOnes(squareMatrix);
        print2DArray(squareMatrix);
        // 14
        int[] customArray = createArray(10, 7);
        printArray(customArray);
    }

    // 1
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2
    public static void checkSumSign() {
        int a = 15;
        int b = -10;
        int sum = a + b;
        if (sum >= 0) System.out.println("Сумма положительная");
        else System.out.println("Сумма отрицательная");
    }

    // 3
    public static void printColor() {
        int value = 75;
        if (value <= 0) System.out.println("Красный");
        else if (value <= 100) System.out.println("Желтый");
        else System.out.println("Зеленый");
    }

    // 4
    public static void compareNumbers() {
        int a = 8;
        int b = 12;
        if (a >= b) System.out.println("a >= b");
        else System.out.println("a < b");
    }

    // 5
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6
    public static void checkPositiveNegative(int number) {
        if (number >= 0) System.out.println("положительное");
        else System.out.println("отрицательное");
    }

    // 7
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8
    public static void printStringMultipleTimes(String str, int count) {
        for (int i = 0; i <= count; i++) System.out.println(str);
    }

    // 9
    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // 10
    public static void invertArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (array[i] == 0) ? 1 : 0;
        }
    }

    // 11
    public static int[] fillArrayWithNumbers() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) array[i] = i + 1;
        return array;
    }

    // 12
    public static void multiplyLessThanSix(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) array[i] *= 2;
        }
    }

    // 13
    public static void fillDiagonalWithOnes(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            matrix[i][i] = 1;
            matrix[i][n - 1 - i] = 1;
        }
    }

    // 14
    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < array.length; i++) array[i] = initialValue;
        return array;
    }

    public static void printArray(int[] array) {
        for (int value : array) System.out.print(value + " ");
        System.out.println();
    }

    public static void print2DArray(int[][] array) {
        for (int[] row : array) {
            for (int value : row) System.out.print(value + " ");
            System.out.println();
        }
    }
}