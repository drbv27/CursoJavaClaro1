package ejerciciosClase;

// 1. Para usar la clase Scanner, primero debemos importarla.
// Esta línea siempre va al principio del archivo.
import java.util.Scanner;

/**
 * Este programa demuestra cómo recibir datos (input) del usuario
 * a través de la consola.
 */
public class InteraccionUsuario {
    public static void main(String[] args) {
        // 2. Creamos un objeto de la clase Scanner.
        // Lo llamaremos "lector" y le decimos que lea desde la entrada del sistema (el teclado).
        Scanner lector = new Scanner(System.in);

        System.out.println("Por favor, introduce tu nombre:");

        // 3. Usamos el método .nextLine() para leer una línea completa de texto.
        // El programa se detendrá aquí hasta que el usuario escriba algo y presione Enter.
        String nombreUsuario = lector.nextLine();

        System.out.println("Ahora introduce tu edad:");

        // 3. Usamos el método .nextInt() para leer un número entero.
        int edadUsuario = lector.nextInt();

        // Mostramos un saludo personalizado con los datos que recibimos.
        System.out.println("¡Hola " + nombreUsuario + "! Tienes " + edadUsuario + " años.");
    }
}