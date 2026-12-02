package quiz;

public class Question {
    private String enunciado;
    private String categoria;
    private Answer[] respuestas;
    private boolean usada;

    //constructores

    public Question(String enunciado, String categoria, Answer[] respuestas) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.respuestas = respuestas;
        this.usada = false;
    }

    //getters

    public String getEnunciado() {
        return enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public Answer[] getRespuestas() {
        return respuestas;
    }

    public boolean isUsada() {
        return usada;
    }

    //setters

    public void setUsada(boolean usada) {
        this.usada = usada;
    }

    public Answer obtenerRespuestaCorrecta() {
        for (Answer respuesta : respuestas) {
            if (respuesta.isCorrecta()) {
                return respuesta;
            }
        }
        return null;
    }
}
