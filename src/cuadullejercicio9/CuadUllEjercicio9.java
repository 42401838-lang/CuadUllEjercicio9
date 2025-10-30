/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuadullejercicio9;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class CuadUllEjercicio9 {

    // Método que calcula el residuo (a % b)
    public static int obtenerResultado(int a, int b) {
        int resultado = a % b;
        return resultado;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese el primer numero (a): ");
        int a = entrada.nextInt();
        
        System.out.print("Ingrese el segundo numero (b): ");
        int b = entrada.nextInt();
        
        int resultado = obtenerResultado(a, b);
        
        System.out.println("El resultado de la expresion (" + a + " % " + b + ") es: " + resultado);
    }
}
