package org.yourcompany.Test;

import java.util.ArrayList;

public class Test {

    private ArrayList<Pregunta> preguntes;
    private int[] respostesUsuari;
    private int posicioActual;
    private int numPregunta;

    public Test(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
        this.respostesUsuari = new int[preguntes.size()];
        this.posicioActual = posicioActual;
        this.numPregunta = 0;

        for (int i = 0; i < respostesUsuari.length; i++) {
            respostesUsuari[i] = -1;
        }
    }

    public String getEnunciatPreguntaActual() {
        return preguntes.get(numPregunta).getEnunciat();
    }

    public String[] getRespostesPreguntaActual() {
        return preguntes.get(numPregunta).getRespostes();
    }

    public int getNumeroPregunta() {
        return numPregunta;
    }

    public void respondre(int resposta) {
        respostesUsuari[numPregunta] = resposta;
    }

    public boolean anarEndavant() {
        if (numPregunta < preguntes.size() - 1) {
            numPregunta++;
            return true;
        }
        return false;
    }

    public boolean anarEndarrera() {
        if (numPregunta > 0) {
            numPregunta--;
            return true;
        }
        return false;
    }

    public double solucionarTest() {
        if (preguntes.isEmpty()) return 0.0;

        double puntsPerCorrecta = 10.0 / preguntes.size();
        double total = 0.0;

        for (int i = 0; i < preguntes.size(); i++) {
            int respostaUsuari = respostesUsuari[i];
            if (respostaUsuari == -1) continue;
            int correcta = preguntes.get(i).getCorrecta();
            int numOpcions = preguntes.get(i).getRespostes().length;
            if (respostaUsuari == correcta) {
                total += puntsPerCorrecta;
            } else {
                total -= (puntsPerCorrecta / numOpcions);
            }
        }

        if (total < 0) total = 0;
        return Math.round(total * 100.0) / 100.0;
    }

    
}

