package soluciones;

import java.util.Scanner;

public class CalculadoraCompleta {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.println("--- Calculadora Completa ---");

        // Usamos double para permitir números con decimales desde el inicio
        System.out.println("Introduce el primer número:");
        double numero1 = lector.nextDouble();

        System.out.println("Introduce el segundo número:");
        double numero2 = lector.nextDouble();

        // Realizamos las cuatro operaciones
        double suma = numero1 + numero2;
        double resta = numero1 - numero2;
        double multiplicacion = numero1 * numero2;
        double division = numero1 / numero2; // Al ser doubles, la división ya es decimal

        // Mostramos todos los resultados
        System.out.println("--- Resultados ---");
        System.out.println(numero1 + " + " + numero2 + " = " + suma);
        System.out.println(numero1 + " - " + numero2 + " = " + resta);
        System.out.println(numero1 + " * " + numero2 + " = " + multiplicacion);
        System.out.println(numero1 + " / " + numero2 + " = " + division);
    }
}