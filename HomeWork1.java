
//Домашняя работа 1
package kz.kaznu.mira.java1;

import java.util.Scanner;

public class HomeWork1 {

    public static void main(String[] args) {
        greetings();
        checkSign(3, 6,-19);
        selectColor();
        compareNumbers(8,4);
        addOrSubstractAndPrint(55, 3, false);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от 1 до 5");
        int result = scanner.nextInt();

        if (result == 1) {
            greetings();
        }
        else if (result == 2) {
            checkSign(3,6,-19);
        }
        else if (result == 3){
            selectColor();
        }
        else if (result == 4) {
            compareNumbers(5,9);
        }
        else if (result == 5) {
            addOrSubstractAndPrint(56,3,false);
        }
    }

    /* - (1) Реализуйте метод greetings(),
    который при вызове должен отпечатать в столбец 4 слова: Hello, World, from, Java; */
    public static void greetings() {
        System.out.println("Hello");
        System.out.println("World");
        System.out.println("from");
        System.out.println("Java");

    }

    /* - (2) Реализуйте метод checkSign(..), принимающий в качестве аргументов 3 int переменные a, b и c.
    Метод должен посчитать их сумму, и если она больше или равна 0,
    то вывести в консоль сообщение “Сумма положительная”, в противном случае - “Сумма отрицательная”; */
    public static void checkSign(int a, int b, int c) {
        int sum = a + b + c;
        if (sum >= 0) {
            System.out.println("Сумма положительна");
        }
        else {
            System.out.println("Сумма отрицательна");
        }
    }
/*(3) Реализуйте метод selectColor() в теле которого задайте int переменную data с любым начальным значением.
Если data меньше 10 включительно, то в консоль должно быть выведено сообщение “Красный”,
если от 10 до 20 включительно, то “Желтый”, если больше 20 - “Зеленый”;*/
    public static void selectColor() {
        int data = 20;
        if (data <= 10){
            System.out.println("Красный");
        }
        else if (data <= 20){
            System.out.println("Желтый");
        }
        else if (data > 20) {
            System.out.println("Зеленый");
        }

    }

    /* (4) Реализуйте метод compareNumbers(),
    в теле которого объявите две int переменные a и b с любыми начальными значениями.
    Если a больше или равно b, то необходимо вывести в консоль сообщение “a >= b”, в противном случае “a < b”; */
    public static void compareNumbers(int a, int b) {
        if (a >= b) {
            System.out.println("a >= b");
        }
        else {
            System.out.println("a < b");
        }

    }
    /* (5) Создайте метод addOrSubtractAndPrint(int initValue, int delta, boolean increment).
    Если increment = true, то метод должен к initValue прибавить delta и отпечатать в консоль результат,
    в противном случае - вычесть; */
    public static void addOrSubstractAndPrint(int initValue, int delta, boolean increment) {
        if (increment) {
            System.out.println(initValue + delta);
        }
        else {
            System.out.println(initValue - delta);
        }

    }


}

