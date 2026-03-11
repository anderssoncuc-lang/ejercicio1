
package main;

import java.util.Scanner;

public class Main {
 
    static Scanner teclado = new Scanner(System.in);
     static String [][] matriz = new String [3][3]; 
      static String [] jugador = new String [2];
      static  String j1 = " X ";
      static  String j2 = " O ";
      
    public static void main(String[] args) {
     
      System.out.println("/*/*/* GA3 */*/*/");
      int op;
      
             do {
           menu();
           op = teclado.nextInt();
           
           switch(op){
               case 0 -> Anadir(jugador);
               case 1 -> Jugador1(matriz);
               case 2 -> Jugador2(matriz);
               case 3 -> Ganador1(matriz, jugador);
             
               case 4 -> System.out.println("Muchas Gracias por Jugar!!!!");
               default -> System.out.println("Opcion invalida");   
         }
       } while (op != 5);
    }
          
   
    
    
       public static void menu(){
        System.out.println("\n/*/*/* BIENBENIDO AL JUEGO DE TOTITO */*/*/");
        System.out.println("0. Anadir Jugadores. ");
        System.out.println("1. Juega Jugador 1");
        System.out.println("2. Juega Jugador 2");
        System.out.println("3. Validar ganador");
        System.out.println("4. Salir");

}
    
       public static void Matriz( String [][] matriz) {
        System.out.println("//// TOTITO////");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
       
    public static void Anadir( String [] jugador){
        System.out.println("\n Anade el Nombre de tu Jugador.");
        System.out.println("Ingrese el nombre del Jugador 1:");
        String nombre1 = teclado.next();
        System.out.println("Ingrese el Nombre del Jugador 2.");
        String nombre2 = teclado.next();
        jugador [0] = nombre1;
        jugador [1] = nombre2;
        
        
        
    }
    
    public static void Jugador1(String [][] matriz){
        System.out.println("\n /*/*/* JUEGA EL JUGADOR 1 */*/*/");
        System.out.println("Empieza el jugador "+ jugador [0]);
        System.out.println("Ingrese el numero de Fila del 0 al 2: ");
        int fila = teclado.nextInt();
        System.out.println("Ingrese el numero de Columna del 0 al 2:");
        int culm = teclado.nextInt();
        for (int i = 0; i < matriz.length; i++) {
            if (fila==i) {
                for (int j = 0; j < matriz[0].length; j++) {
                    if (culm==j) {
                        matriz [i] [j] = j1;
                        
                        
                    }
                    
                }
                
            }
            
            
        }
        Matriz(matriz);
    }
    
    public static void Jugador2(String [][]  matriz){
        System.out.println("\n /*/*/* JUEGA EL JUGADOR 2 */*/*/");
        System.out.println("Empieza el jugador "+   jugador [1]);
        System.out.println("Ingrese el numero de Fila del 0 al 2: ");
        int fila = teclado.nextInt();
        System.out.println("Ingrese el numero de Columna del 0 al 2:");
        int culm = teclado.nextInt();
        for (int i = 0; i < matriz.length; i++) {
            if (fila==i) {
                for (int j = 0; j < matriz[0].length; j++) {
                    if (culm==j) {
                        matriz [i] [j] = j2;
                        
                        
                    }
                    }
                    
                
                
            }
            
            
        }
        Matriz(matriz);
    }
    
    public static void Ganador1( String [][] matriz1, String Jugador[]){
         System.out.println("\n /*/*/* REVELCAION DE GANADOR!!!!  */*/*/");
             if(matriz1[0][0]=="X"&& matriz1[0][1]=="X"&&matriz1[0][2]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
        if(matriz1[1][0]=="X"&& matriz1[1][1]=="X"&&matriz1[1][2]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
        if(matriz1[2][0]=="X"&& matriz1[2][1]=="X"&&matriz1[2][2]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
        if(matriz1[0][0]=="X"&& matriz1[1][0]=="X"&&matriz1[2][0]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
        if(matriz1[0][1]=="X"&& matriz1[1][1]=="X"&&matriz1[2][1]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
        if(matriz1[0][0]=="X"&& matriz1[0][1]=="X"&&matriz1[0][2]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
        }
          if(matriz1[0][2]=="X"&& matriz1[1][2]=="X"&&matriz1[2][2]=="X"){
            System.out.println("El Ganador es "+ Jugador[0]);
          }
    }
    
    
    public static void Ganador2(String [][] matriz1, String Jugador[]){
          if(matriz1[0][0]=="O"&& matriz1[0][1]=="O"&&matriz1[0][2]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
        if(matriz1[1][0]=="O"&& matriz1[1][1]=="O"&&matriz1[1][2]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
        if(matriz1[2][0]=="O"&& matriz1[2][1]=="O"&&matriz1[2][2]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
        if(matriz1[0][0]=="O"&& matriz1[1][0]=="O"&&matriz1[2][0]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
        if(matriz1[0][1]=="O"&& matriz1[1][1]=="O"&&matriz1[2][1]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
        if(matriz1[0][0]=="O"&& matriz1[0][1]=="O"&&matriz1[0][2]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
          if(matriz1[0][2]=="O"&& matriz1[1][2]=="O"&&matriz1[2][2]=="O"){
            System.out.println("El Ganador es "+ Jugador[1]);
        }
    }
        
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
