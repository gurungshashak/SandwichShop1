package com.pluralsight;

import java.util.Scanner;

public class Sandwich {
    public static void main(String[] args) {
        double regPrice = 5.45;
        double lagPrice = 8.95;

        Scanner input = new Scanner(System.in);
        System.out.print("How Old are you: ");
        int age = input.nextInt();
        input.nextLine();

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

        System.out.print("Would you like load (yes/no): ");
        String load = input.nextLine();

        if (load.equals("yes")) {
            regPrice = regPrice + 1;
            lagPrice = lagPrice + 1;
        }
        System.out.println("Reugal price is " + regPrice);
        System.out.println("Lag price is " + lagPrice);




    }
}
