package org.example;
public class Main {
    public static void main(String[] args) {

        Task_1 task1 = new Task_1();
        System.out.println("\nРезультаты выполнения первого задания:");
        System.out.println(task1.compare());
        System.out.println("Сумма: " + task1.add());
        System.out.println("Разность: " + task1.subtract());
        System.out.println("Произведение: " + task1.multiply());
        System.out.println("Частное: " + task1.divide());

        Task_2 task2 = new Task_2();
        System.out.println("\nРезультаты выполнения второго задания:");
        System.out.println("\nСравнение с учетом регистра:");
        System.out.println(task2.compare());
        System.out.println("\nСравнение без учета регистра:");
        System.out.println(task2.compareIgnoreCase());

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9,10};
        System.out.println("\nРезультаты выполнения третьего задания:");
        Task_3 task3 = new Task_3();
        task3.getEvenNumbers(numbers);
    }
}