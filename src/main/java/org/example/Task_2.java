/*
Написать программу, которая принимает на вход две строки (a и b) и сравнивает их.
В результате сравнения в консоль должно быть выведено одно из сообщений:
"Строки неидентичны" или "Строки идентичны"
 */
package org.example;

import java.util.Scanner;

public class Task_2 {
    private String s1;
    private String s2;

    public Task_2() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первую строку:");
        this.s1 = scanner.nextLine();
        System.out.println("Введите вторую строку:");
        this.s2 = scanner.nextLine();
    }

    //вариант, если важен регистр
    public String compare() {

        if (s1 == null || s2 == null) {
            return "Одна из строк не инициализирована";
        }

        if (s1.trim().equals(s2.trim())) {
            return "Строки идентичны";
        } else {
            return "Строки неидентичны";
        }
    }

    //вариант, если регистр не важен
    public String compareIgnoreCase() {

        if (s1 == null || s2 == null) {
            return "Одна из строк не инициализирована";
        }

        if (s1.trim().equalsIgnoreCase(s2.trim())) {
            return "Строки идентичны";
        } else {
            return "Строки неидентичны";
        }
    }
}

