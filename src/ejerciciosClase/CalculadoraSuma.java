package ejerciciosClase;

import java.util.Scanner;

/**
 * Ejercicio práctico guiado durante la clase.
 * Suma dos números enteros introducidos por el usuario.
 */
public class CalculadoraSuma {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.println("--- Calculadora de Suma ---");

        System.out.println("Introduce el primer número entero:");
        int numero1 = lector.nextInt();

        System.out.println("Introduce el segundo número entero:");
        int numero2 = lector.nextInt();

        // Realizamos la operación aritmética
        int resultadoSuma = numero1 + numero2;

        // Mostramos el resultado de forma clara
        System.out.println("El resultado de la suma de " + numero1 + " y " + numero2 + " es: " + resultadoSuma);
    }
}