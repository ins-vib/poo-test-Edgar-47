package org.yourcompany.Test;

public class Pregunta {
    private String enunciat;
    private String[] respostes;
    private int correcta;
    private int NumeroPregunta;
    
    // Haureu de crear:
    // - Constructor
    // - Mètodes getter i setter

    public int getNumeroPregunta() {
        return NumeroPregunta;
    }

    public void setNumeroPregunta(int numeroPregunta) {
        NumeroPregunta = numeroPregunta;
    }

    public Pregunta(String enunciat, String[] respostes, int correcta) {
        this.enunciat = enunciat;
        this.respostes = respostes;
        this.correcta = correcta;
    }

    public String getEnunciat() {
        return enunciat;
    }

    public void setEnunciat(String enunciat) {
        this.enunciat = enunciat;
    }

    public String[] getRespostes() {
        return respostes;
    }

    public void setRespostes(String[] respostes) {
        this.respostes = respostes;
    }

    public int getCorrecta() {
        return correcta;
    }

    public void setCorrecta(int correcta) {
        this.correcta = correcta;
    }

}
