package ejerciciosClase;

/**
 * Este programa demuestra la declaración y uso de variables
 * con los tipos de datos fundamentales en Java.
 */
public class TiposDeDatos {
    public static void main(String[] args) {
        // String: para almacenar cadenas de texto. Siempre entre comillas dobles.
        String nombreColaborador = "Ana Rodriguez";

        // int: para almacenar números enteros.
        int edad = 28;

        // double: para almacenar números con decimales.
        double altura = 1.65;

        // boolean: para almacenar valores de verdad (verdadero o falso).
        boolean estaActiva = true;

        // Usamos el operador '+' para concatenar (unir) texto y variables al imprimir.
        System.out.println("Nombre: " + nombreColaborador);
        System.out.println("Edad: " + edad + " años.");
        System.out.println("Altura: " + altura + " metros.");
        System.out.println("¿Está activa en la empresa? " + estaActiva);

        // Ejemplo de operador aritmético
        int anioNacimiento = 1995;
        int anioActual = 2023; // Podríamos obtenerlo del sistema, pero lo definimos para simplificar.
        int edadCalculada = anioActual - anioNacimiento;

        System.out.println("Su edad calculada es: " + edadCalculada);
    }
}