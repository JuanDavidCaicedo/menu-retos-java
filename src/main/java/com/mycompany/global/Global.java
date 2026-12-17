package com.mycompany.global;

import java.util.Scanner;
import java.util.Random;
import java.time.LocalDate;

/**
 *
 * @author Juan David Caicedo Moreno
 */
public class Global {

    static Scanner opcion = new Scanner(System.in);

    public static void main(String[] args) {
        int op = 3;
        while (op != 0) {
            System.out.println("Seleccion opcion (0 salir, 1-5 retos):");
            String texto = opcion.nextLine();
            try {
                op = Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                op = -1;
            }
            switch (op) {
                case 0:
                    break;
                case 1:
                    fitxerUsuari();
                    break;
                case 2:
                    sorteigTaquilla();
                    break;
                case 3:
                    dataDeCita();
                    break;
                case 4:
                    cartellAvis();
                    break;
                case 5:
                    pressupostBreu();
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
        opcion.close();
    }

    // ejercicio 1
    public static void fitxerUsuari() {
        System.out.println("Introduzca su nombre");
        String nombre = opcion.nextLine().toUpperCase().trim();
        int largo = nombre.length();
        System.out.println(nombre + ":" + largo);
    }

    // ejercicio 2
    public static void sorteigTaquilla() {
        Random generador = new Random();
        int taquilla = generador.nextInt(30) + 1;
        System.out.println("Tu taquilla es la numero " + taquilla);
    }

    // ejercicio 3
    public static void dataDeCita() {
        LocalDate cita = LocalDate.of(2027, 3, 15);
        System.out.println("Año: " + cita.getYear());
        System.out.println("Mes: " + cita.getMonthValue());
        System.out.println("Dia: " + cita.getDayOfMonth());
    }

    // ejercicio 4
    public static void cartellAvis() {
        StringBuilder cartell = new StringBuilder();
        cartell.append("=== TALLER DE PROGRAMACION ===").append("\n");
        cartell.append("Dia: 15 de marzo").append("\n");
        cartell.append("Material: portatil con NetBeans").append("\n");
        cartell.append("¡Os esperamos!");
        String textFinal = cartell.toString();
        System.out.println(textFinal);
    }

    // ejercicio 5
    public static void pressupostBreu() {
        double materials = 45.678;
        double maObra = 120.333;
        double desplacament = 15.255;
        double total = materials + maObra + desplacament;
        double totalArrodonit = Math.round(total * 100) / 100.0;
        System.out.println("Materiales: " + materials + " | Mano de obra: " + maObra
                + " | Desplazamiento: " + desplacament + " | TOTAL: " + totalArrodonit);
    }
}
