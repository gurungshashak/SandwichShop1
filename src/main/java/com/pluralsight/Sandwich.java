package com.pluralsight;

public class Sandwich {
    public static void main(String[] args) {
        double regPrice = 5.45;
        double lagPrice = 8.95;

        int age = 16;

        if (age <= 17) {
            System.out.println("Regual price is " + (regPrice -(regPrice*.10)));
            System.out.println("Lag price is " + (lagPrice -(lagPrice*.10)));
        }  else if (age >= 65 ) {
            System.out.println("Regual price is " + (regPrice -(regPrice*.20)));
            System.out.println("Lag price is " + (lagPrice -(lagPrice*.20)));
        }  else {
            System.out.println("Reugal price is " + regPrice);
            System.out.println("Large price is " + lagPrice);

        }


    }
}
