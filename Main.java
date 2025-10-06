package com.gabriel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Digite o número: ");
        num = sc.nextInt();

        boolean primo = true;
        if (num <= 1) {
            primo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    primo = false;
                    break;
                }
            }
        }

        if (primo) {
            System.out.println("O número é primo!");
        }

        else if (num % 2 != 0) {
            if (num % 3 != 1) {
                System.out.println("O número é ímpar!");
            } else {
                System.out.println("O número é primo!");
            }
        } else {
            System.out.println("O número é par");
        }
    }
}