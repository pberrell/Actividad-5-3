/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionarreglodecimales;
import java.util.Scanner;

public class GestionArregloDecimales {

    public static void main(String[] args) {
        try ( 
                Scanner scanner = new Scanner(System.in)) {
            final int TAMANO = 10; 
            double[] arregloDecimales = new double[TAMANO];
            double promedio;
            System.out.println("--- GESTION DE ARREGLO DE 10 DECIMALES ---");
            System.out.println("1. Llenado del arreglo");
            arregloDecimales = llenarArreglo(scanner, arregloDecimales);
            System.out.println("2. Contenido del arreglo");
            mostrarArreglo(arregloDecimales);
            System.out.println("3. Calculo del promedio");
            promedio = calcularPromedio(arregloDecimales);
            System.out.printf("El promedio de los elementos es: %.2f%n", promedio);
        }
    }
    public static double[] llenarArreglo(Scanner sc, double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Ingrese el numero decimal para la posicion [%d]: ", i);
            arr[i] = sc.nextDouble();
        }
        System.out.println(" Arreglo llenado exitosamente.");
        return arr;
    }
    public static void mostrarArreglo(double[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%.2f", arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }
    public static double calcularPromedio(double[] arr) {
        double suma = 0.0;
        for (double elemento : arr) {
            suma += elemento;
        }
        if (arr.length > 0) {
            return suma / arr.length;
        } else {
            return 0.0;
        }
    }
}
