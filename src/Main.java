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
        switch (year) {
            case 2000:
            case 2004:
            case 2008:
            case 2012:
            case 2016:
            case 2020:
            case 2024:
                System.out.println(year + " год является високосным!");
                break;
            case 2001:
            case 2002:
            case 2003:
            case 2005:
            case 2006:
            case 2007:
            case 2009:
            case 2010:
            case 2011:
            case 2013:
            case 2014:
            case 2015:
            case 2017:
            case 2018:
            case 2019:
            case 2021:
            case 2022:
            case 2023:
            case 2025:
                System.out.println(year + " год не является високосным!");
                break;
            default:
                System.out.println();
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