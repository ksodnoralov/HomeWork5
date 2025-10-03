//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        //Задача 1//
        System.out.println(" ");
        System.out.println("Задача 1");
        int clientOS = 0;
        if (clientOS == 1) {
            System.out.println("Установите версию приложения на Android по ссылке .... ");
        } else if (clientOS == 0) {
            System.out.println("Установите версию приложения на iOS по ссылке .... ");
        } else {
            System.out.println("Введите корректный тип ОС");
        }

        //Задача 2//
        System.out.println(" ");
        System.out.println("Задача 2");
        int clientDeviceYear = 2015;
        if (clientDeviceYear <= 2015 && clientOS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке...");
        } else if (clientDeviceYear <= 2015 && clientOS == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке...");
        } else if (clientDeviceYear > 2015 && clientOS == 1) {
            System.out.println("Установите версию приложения на Android по ссылке .... ");
        } else if (clientDeviceYear > 2015 && clientOS == 0) {
            System.out.println("Установите версию приложения на iOS по ссылке .... ");
        } else {
            System.out.println("Ошибка.");
        }

        //Задание 3//
        System.out.println(" ");
        System.out.println("Задача 3.");
        int year = 2021;
        if (year <= 1584) {
            System.out.println("Високосный год пока не придуман");
        } else if (year % 400 == 0) {
            System.out.println("Год является високосным");
        } else if (year % 100 == 0) {
            System.out.println("Год не является високосным");
        } else if (year % 4 == 0) {
            System.out.println("Год является високосным");
        } else {
            System.out.println("Год не является високосным");
        }


        //Задание 4//
        System.out.println(" ");
        System.out.println("Задача 4");
        int deliveryDistanse = 100;
        if (deliveryDistanse < 20) {
            System.out.println("Потребуется дней: 1");
        } else if (deliveryDistanse >= 20 && deliveryDistanse <60) {
            System.out.println("Потребуется дней: 2");
        } else if (deliveryDistanse >= 60 && deliveryDistanse <= 100) {
            System.out.println("Потребуется дней: 3");
        } else {
            System.out.println("Доставки нет.");
        }


        //Задача 5//
        System.out.println(" ");
        System.out.println("Задача 5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println("Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Осень");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }

    }
}