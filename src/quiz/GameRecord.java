package quiz;

import java.time.LocalDateTime;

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
}