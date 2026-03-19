/*
Задан массив целых чисел: [1, 2, 3, 4, 5, 6, 7, 8, 9,10]
необходимо написать программу, которая выведет в консоль все чётные числа.
 */
package org.example;

public class Task_3 {
    public void getEvenNumbers(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
            }
        }
    }
}
