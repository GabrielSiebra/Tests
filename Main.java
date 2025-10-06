package com.gabriel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;

        System.out.print("Digite o número: ");
        num = sc.nextInt();
        if(num%2 != 0){
            if(num%3 != 1){
                System.out.println("O número é ímpar!");
            }else {
                System.out.println("O número é primo!");
            }
        }else{
            System.out.println("O número é par");
        }

    }
}