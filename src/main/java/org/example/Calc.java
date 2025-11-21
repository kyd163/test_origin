package org.example;

public class Calc {
    public int summ(int a, int b){
        int result;
        result = a + b;
        System.out.println("Сумма" + a + " и " + b + " равно " + result);
        System.out.printf("Сумма %d и %d равна %d", a, b, result);
        return result;
    }
    public int subtraction ( int b, int c){
        int result;
        result = b - c;
        System.out.println();
        System.out.println("Вычитание" + b + " и " + c + " равно " + result);
        System.out.printf("Вычитание %d и %d равно %d", b, c, result);
        return result;
    }
}
