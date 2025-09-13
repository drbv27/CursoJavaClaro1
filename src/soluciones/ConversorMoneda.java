package soluciones;

import java.util.Scanner;

public class ConversorMoneda {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        // 1. Definimos la tasa de cambio como una constante.
        // La palabra 'final' significa que su valor no puede cambiar.
        final double TASA_CAMBIO_CRC_POR_USD = 500.0;

        System.out.println("--- Conversor de USD a CRC ---");
        System.out.println("Tasa de cambio: 1 USD = " + TASA_CAMBIO_CRC_POR_USD + " CRC");

        // 2. Pedimos al usuario la cantidad en dólares
        System.out.println("Introduce la cantidad de dólares (USD) a convertir:");
        double dolares = lector.nextDouble();

        // 3. Calculamos el monto equivalente
        double colones = dolares * TASA_CAMBIO_CRC_POR_USD;

        // 4. Mostramos el resultado
        System.out.println(dolares + " dólares (USD) equivalen a " + colones + " colones (CRC).");
    }
}