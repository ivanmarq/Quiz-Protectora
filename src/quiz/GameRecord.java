package quiz;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String nombreUsuario;
    private LocalDateTime fechaFinalizacion;
    private int aciertos;
    private int errores;

    //constructores
    public GameRecord(String nombreUsuario, LocalDateTime fechaFinalizacion, int aciertos, int errores) {
        this.nombreUsuario = nombreUsuario;
        this.fechaFinalizacion = fechaFinalizacion;
        this.aciertos = aciertos;
        this.errores = errores;
    }

    public GameRecord(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    //getters

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public LocalDateTime getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getErrores() {
        return errores;
    }

    public void mostrarRegistro(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("----RESULTADOS DEL QUIZ----");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Fecha y hora: " + fechaFinalizacion.format(formato));
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
    }
}
