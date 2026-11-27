/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7p1_bisharalanza;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author bisha
 */
public class Lab7P1_BisharaLanza {
static Scanner leer = new Scanner(System.in);
    static Random r = new Random();
   
    public static void main(String[] args) {
       int opcion = menu();
             while (opcion!=4) {
        switch (opcion) {
            case 1:
                System.out.println("ingrese el tamaño de la matriz");
               int tam=leer.nextInt();
               while (tam<4 || tam>9);
                    System.out.println("ingrese valor minimo");
                    int min=leer.nextInt();
                    while (min<=0);
                        System.out.println("ingrese el valor maximo");
                        int max=leer.nextInt();
                        while (max<=min);
                            ejercicio1(min, max, tam);
                        
                    
               
                
                break;
            case 2: 
                break;
            case 3:
                break;
            default:
                System.out.println("opcion no valida");
        }
        opcion=menu();
             }
    }
    public static int menu(){
    System.out.println(" 1. Overhyped 6");
    System.out.println(" 2. Monstrous de U ");
    System.out.println(" 3. Rotando de chamba ");
    System.out.println(" 4. Salir ");
    int op=leer.nextInt();
    return op;
    }
    public static void ejercicio1 (int min, int max, int tam) {

        int[][] matriz = genMatriz(min, max, tam);

        System.out.println("Matriz generada:");
        PrintMatriz(matriz);

        int resultado1 = sumaZ(matriz);
        int resultado2 = sumaDiag(matriz);

        System.out.println("Suma en Z: " + resultado1);
        System.out.println("Suma en diagonal: " + resultado2);

        double resultadoFinal = OperacionZ(min, max, tam);

        System.out.println("Resultado final:" + resultadoFinal);
    }

    public static int [] [] genMatriz (int min, int max, int tam){
        int [][] matrix = new int [tam][tam];
        for (int i=0; i<tam; i++){
            for (int j=0; j<tam; j++){
                matrix[i][j]=min+r.nextInt(max-min+1);
            }
        }
        return matrix;
    }
    public static int sumaZ(int[][]matrix){
        int suma=0;
        for (int i=0; i<matrix.length; i++){
            for (int j=0; j<matrix[i].length; j++){
                if (i==0||i==matrix.length -1|| i+j== matrix.length-1){
                    suma += matrix[i][j];
                }
            }
        }
        return suma;
    }
    public static int sumaDiag(int [][] matrix){
        int suma=0;
        for (int i=0; i<matrix.length; i++){
            suma +=matrix[i][i];
            
        }
        return suma;
    }
    public static int OperacionZ (int min, int max, int tam){
        int[][] matriz = genMatriz(min, max, tam);
        int resultado1= sumaZ(matriz);
        int resultado2= sumaDiag(matriz);
        int resultado=resultado1*resultado2;
        
     return resultado;
    }
    public static void PrintMatriz (int [][] matrix){
    for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("[" + matrix[i][j] + "]");
            }
            System.out.println();
        }
}
}
