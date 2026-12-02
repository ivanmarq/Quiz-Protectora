package quiz;

public class Answer {
    private char opcion;
    private String texto;
    private boolean correcta;

    //constructores

    public Answer(String texto, char opcion, boolean correcta) {
        this.texto = texto;
        this.opcion = opcion;
        this.correcta = correcta;
    }

    //getters

    public char getOpcion() {
        return opcion;
    }

    public String getTexto() {
        return texto;
    }

    public boolean isCorrecta() {
        return correcta;
    }
}
