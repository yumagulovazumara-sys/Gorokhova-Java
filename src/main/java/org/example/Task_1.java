/*
Написать программу, которая принимает на вход два целых числа (a и b) и совершает с ними следующие действия:
- сравнивает эти два числа и возвращает результат сравнения путем вывода в консоль одного из вариантов:
"a > b", "a < b" или "a = b";
- совершает с этими числами операции сложения, вычитания, деления и умножения и результат выводит в консоль.
 */
package org.example;

import java.util.Scanner;

public class Task_1 {
    private int a;
    private int b;

    public Task_1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите целое число (a):");
        this.a = scanner.nextInt();

        System.out.println("Введите целое число (b):");
        this.b = scanner.nextInt();
    }

    public String compare() {
        if (a > b) {
            return "a > b";
        } else if (a < b) {
            return "a < b";
        } else {
            return "a = b";
        }
    }

    public int add() {
        return a + b;
    }

    public int subtract() {
        return a - b;
    }

    public int multiply() {
        return a * b;
    }

    public double divide() {
        // Добавим проверку деления на ноль
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль!");
        }
        return (double) a / b;
    }
}