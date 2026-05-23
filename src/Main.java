//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Задача 1");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + 1 + " ");
        }
        System.out.println();
        System.out.println("Задача 2");
        for (int i = 10; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 3");
        for (int i = 0; i < 17; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 4");
        for (int i = 10; i >= -10; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 5");
        for (int i = 1904; i <= 2096; i += 4) {
            System.out.println(i + " год является високосным");
        }
        System.out.println();
        System.out.println("Задача 6");
        for (int i = 7; i < 100; i += 7) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 7");
        for (int i = 1; i < 1000; i *= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 8");
        int savings = 0;
        for (int i = 0; i < 12; i++) {
            savings = savings + 29000;
            System.out.println("Месяц " + (i + 1) + ", сумма накоплений равна " + savings + " рублей");
        }
        System.out.println();
        System.out.println("Задача 9");
        double Savings = 0;
        for (int i = 0; i < 12; i++) {
            Savings = Savings + (Savings * 0.01) + 29000;
            System.out.println("Месяц " + (i + 1) + ", сумма накоплений равна " + Savings + " рублей");
        }
        System.out.println();
        System.out.println("Задача 10");
        int number = 2;
        for (int i = 0; i < 10; i++) {
            System.out.println(number + "*" + (i + 1) + "=" + number * (i + 1));
        }

    }
}