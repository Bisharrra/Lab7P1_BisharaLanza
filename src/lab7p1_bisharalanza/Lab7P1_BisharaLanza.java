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
                   ejercicio1(); 
                break;
            case 2: 
                
                     ejercicio2();
                break;
            case 3:
                ejercicio3();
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
    public static void ejercicio1 () {
        int min;
        int tam;
        int max;
System.out.println("ingrese el tamaño de la matriz");
                tam=leer.nextInt();
               while (tam<4 || tam>9);
                    System.out.println("ingrese valor minimo");
                     min=leer.nextInt();
                    while (min<=0);
                        System.out.println("ingrese el valor maximo");
                        max=leer.nextInt();
                        while (max<=min);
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
     public static void ejercicio2() {
         System.out.print("Ingrese el tamaño de la matriz (5 a 11): ");
                  int tam2= leer.nextInt();
                  while (tam2 < 5 || tam2 > 11);
                  System.out.print("Ingrese el numero buscado: ");
              int    numero = leer.nextInt();
                  while (tam2 < 5 || tam2 > 11);
                     System.out.print("Ingrese el numero buscado: ");
                    numero = leer.nextInt();
                    
          int[][] matriz = genMatriz(1, 9, tam2);
        System.out.println("Matriz contruida:");
        PrintMatriz(matriz);
        int[] frecfilas = CalcFrecuencias(matriz, tam2, numero, true);
         int[] freccolumnas = CalcFrecuencias(matriz, tam2, numero, false);
         System.out.println("las frecuencias por fila son:");
        PrintArray(frecfilas);
       System.out.println("las frecuencias por columna  son:");
        PrintArray(freccolumnas);
     }
      public static int[] CalcFrecuencias(int[][] matrix, int tam, int numero, boolean porFila) {
          
          int [] frec= new int [tam];
          for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                if (matrix[i][j] == numero) {
                    if (porFila) {
                        frec[i]++;
                }else{
                        frec[j]++;
                    }
             }
                }
       }
        return frec;
      }
      public static void PrintArray (int []arr){
          for (int i = 0; i < arr.length; i++) {
            System.out.print("[" + arr[i] + "]");
         }
System.out.println();
          
   }
  public static void ejercicio3 (){
       int tam3;
       int min3;
       int max3;                 
           System.out.print("Ingrese el tamaño de la matriz (4 al 9): ");
              tam3 = leer.nextInt();
         while (tam3 < 4 || tam3 > 9);
          System.out.print("Ingrese el valor minimo mayor o igual a 1: ");
                min3 = leer.nextInt();
          while (min3 < 1);
             System.out.print("Ingrese el valor maximo: ");
               max3 = leer.nextInt();
       while (max3 <= min3);
        int[][] matrix = genMatriz(min3, max3, tam3);
        System.out.println("matriz generada: ");
        PrintMatriz(matrix);
        int cantidad= contarPares(matrix);
        if (cantidad==0){
            System.out.println("la matriz no tiene numeros pares");
            
        } else{
            int [] pares= extraerPares(matrix);
        
        System.out.println("numeros pares encontrados:");
        PrintArray(pares);
        }
          
        
}
  public static int contarPares (int [][] matrix){
      int contador=0;
      for (int i=0; i<matrix.length; i++){
           for (int j = 0; j < matrix[i].length; j++) {
         if (matrix[i][j] % 2 == 0) {
         contador++;
         }
      }
      }
      return contador;
  }
  public static int[] extraerPares(int [][] matrix){
      int cantidad= contarPares(matrix);
      int [] arreglo= new int [cantidad];
      int k=0;
      for (int i=0; i<matrix.length; i++){
          for (int j=0; j<matrix.length; j++){
              if (matrix[i][j]%2==0){
              arreglo[k]=matrix[i][j];
              k++;
              }
          }
      }
      return arreglo;
  }
}
     
  
  