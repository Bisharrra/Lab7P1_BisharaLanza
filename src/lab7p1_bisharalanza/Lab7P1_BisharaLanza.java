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
               while (tam < 4 || tam> 9){
                    System.out.println("ingrese valor minimo");
                    int min=leer.nextInt();
                    while (min<=0){
                        System.out.println("ingrese el valor maximo");
                        int max=leer.nextInt();
                        while (max>min){
                            
                        }
                    }
               }
                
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
    public static int [] [] genMatriz (int min, int max, int tam){
        
    }
}
