package main;

import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int[][] matriz1 = new int[4][4];
//        LlenarMatriz(matriz1);
        LlenarMatriz2(matriz1);
        MostrarMatriz(matriz1);

    }

    public static void LlenarMatriz(int[][] matriz) {
        System.out.println("//// LLENANDO LA MATRIZ PREDETERMINADA ////");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = 5;
            }
        }
    }

    public static void LlenarMatriz2(int[][] matriz) {
        System.out.println("//// LLENANDO LA MATRIZ CON SOLICITUD ////");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.println(" >. Ingrese el valor: ");
                int valor = teclado.nextInt();
                matriz[i][j] = valor;
            }
        }
    }

    public static void MostrarMatriz(int[][] matriz) {
        System.out.println("//// MOSTRANDO MATRIZ////");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

}
