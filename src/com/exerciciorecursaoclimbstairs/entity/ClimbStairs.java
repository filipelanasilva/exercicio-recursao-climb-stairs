
package com.exerciciorecursaoclimbstairs.entity;

import java.util.HashMap;

import java.util.Map;

import java.util.Scanner;

public class ClimbStairs {

    private static Map <Integer, Integer> memo = new HashMap<>();

    public ClimbStairs() {

        Scanner scanner = new Scanner(System.in);

        int escada = recebeDegraus(scanner); //Usuário determina a quantidade total de degraus da escada

        scanner.close();

        System.out.println("Há " + maneirasSubirEscada(escada) + " maneiras distintas de subir a escada.");



    }

    private static int recebeDegraus(Scanner entradaScanner) {

        System.out.println("Bem-vindo(a) ao exercício \"Climb Stairs\"!");
        System.out.print("Digite a quantidade de degraus da escada: ");
        int escadaDegraus = entradaScanner.nextInt();
        entradaScanner.nextLine(); // Consome Enter

        while (escadaDegraus <= 0) {

            System.out.printf("A quantidade de %d degraus é inválida, digite novamente: ", escadaDegraus);
            escadaDegraus = entradaScanner.nextInt();
            entradaScanner.nextLine(); // Consome Enter

        }

        return escadaDegraus;

    }

    private static int maneirasSubirEscada(int escada) {

        Integer escadaMemo = memo.get(escada);
        if (escadaMemo != null)

            return escadaMemo;

        if (escada <= 1)
            return 1;

        int totalManeiras = maneirasSubirEscada(escada - 1) + maneirasSubirEscada(escada - 2);
        memo.put(escada, totalManeiras);

        return totalManeiras;

    }

}
