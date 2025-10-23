package com.jerorodriguez;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NumerosPares {

    private static final Logger LOGGER = Logger.getLogger(NumerosPares.class.getName());

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            LOGGER.info("Ingrese un número cualquiera:");
            int numeroIngresado = sc.nextInt();

            // Se obtiene el valor absoluto para evitar errores con números negativos
            int numero = Math.abs(numeroIngresado);
            int contador = 0;

            // Contar los dígitos pares
            while (numero > 0) {
                int digito = numero % 10;
                if (digito % 2 == 0) {
                    contador++;
                }
                numero /= 10;
            }

            // Uso de String.format() para evitar evaluación previa de concatenaciones
            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info(String.format("El número %d contiene %d dígitos pares.", numeroIngresado, contador));
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al procesar la entrada: {0}", e.getMessage());
        }
    }
}