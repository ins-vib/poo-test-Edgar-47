/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.Test;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author alumne
 */
public class Main {
    public Scanner teclat = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();

        Test test = new Test(preguntes);

        boolean finalitzat = false;

        while (!finalitzat) {

            mostrarPregunta(test);

            System.out.println("Tria una opció: (1)Endarrera - (2) Respondre - (3) Endavant - (4) Finalitzar ");
            int opcio = llegirEnter(teclat);

            switch (opcio) {
                case 1 -> { // Atras
                    boolean ok = test.anarEndarrera();
                    if (!ok) System.out.println("Ja ets a la primera pregunta.");
                }
                case 2 -> { // Respondre
                    System.out.print("La teva resposta és: ");
                    int respostaUsuari = llegirEnter(teclat);

                    // L'usuari entra 1..N, però nosaltres guardem 0..N-1
                    test.respondre(respostaUsuari - 1);

                    // Després de respondre es mostra la següent pregunta 
                    test.anarEndavant();
                }
                case 3 -> { // Endavant 
                    boolean ok = test.anarEndavant();
                    if (!ok) System.out.println("Ja ets a la darrera pregunta.");
                }
                case 4 -> { // Finalitzar
                    double nota = test.solucionarTest();
                    System.out.println("Has aconseguit un " + nota);
                    finalitzat = true;
                }
                default -> System.out.println("Opció no vàlida.");
            }
        }

        teclat.close();
        
    }

    private static void mostrarPregunta(Test test) {
        int num = test.getNumeroPregunta() + 1; 
        System.out.print("pregunta " + num + "." + test.getEnunciatPreguntaActual() + " ");

        String[] opcions = test.getRespostesPreguntaActual();
        for (int i = 0; i < opcions.length; i++) {
            System.out.print((i + 1) + "." + opcions[i] + " ");
        }
        System.out.println();
    }

    private static int llegirEnter(Scanner teclat) {
        while (!teclat.hasNextInt()) {
            teclat.next(); 
            System.out.println("Introdueix un número.");
        }
        return teclat.nextInt();
    }

    public static ArrayList<Pregunta> inicialitzarPreguntes() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        
        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[]{"Velàzquez", "Goya", "Picasso"}, 2));
        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[]{"Grimm", "Stevenson", "Carrol"}, 2));
        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[]{"velocitat", "temperatura", "pes"}, 0));
        preguntes.add(new Pregunta("Si el radi d'una circumferència és 4, el seu diàmetre és",
                new String[]{"4", "8", "12", "14"}, 1));
        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[]{"420", "760", "3600"}, 2));
        preguntes.add(new Pregunta("Quin no és un llenguatge de programació",
                new String[]{"java", "php", "samsung"}, 2));
        preguntes.add(new Pregunta("Dins un termòmetre hi trobem",
                new String[]{"aigua", "aigua amb gas", "mercuri"}, 2));
        preguntes.add(new Pregunta("L'Acropolis es troba a",
                new String[]{"Atenes", "Roma", "París"}, 0));
        preguntes.add(new Pregunta("L'element químic amb símbol Fe és ",
                new String[]{"Estronci", "Ferro", "Feril·li"}, 1));
        preguntes.add(new Pregunta("La capital d'Estats Units és",
                new String[]{"Georgetown", "New York", "Washington"}, 2));
        
        return preguntes;
    }
    
}
