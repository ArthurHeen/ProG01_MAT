/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.primeiraaula;
import java.util.Scanner;

/**
 *
 * @author arthu
 */
public class PrimeiraAula {

    public static void main(String[] args) {
        Scanner entrada =  new Scanner(System.in);
        
        int num1;
        int num2;
        System.out.println("Multiplicação");
        
        System.out.println("Digite o primeiro núemro: ");
        num1 = entrada. nextInt();
        
        System.out.println("Digite o segundo núemro: ");
        num2 = entrada.nextInt();
        
        Multiplicacao mult = new Multiplicacao(num1, num2);
        int resultado = mult.calcular();
        
        System.out.println("O resultado da multiplicação é: " + resultado);
    }
}

