package quiz;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    // atributos

    private QuestionBank bancoPreguntas;
    private ArrayList<GameRecord> registrosPartidas;
    private String nombreUsuario;
    private int aciertos = 0;
    private int errores = 0;
    private int consecutivos = 0;
    private int preguntasRespondidas = 0;
    private double porcentaje;

    private String mensaje0a33 = "¡Vaya! Fallaste muchas!";
    private String mensaje34a66 = "¡Buen trabajo!";
    private String mensaje67a99 = "¡Excelente!";
    private String mensaje100 = "¡Acertaste todas!";

    private Scanner scanner = new Scanner(System.in);

    // constructores

    public QuizEngine(QuestionBank bancoPreguntas) {
        this.bancoPreguntas = bancoPreguntas;
        this.registrosPartidas = new ArrayList<>();
    }

    // metodos

    public void iniciarQuiz() {
        pedirNombreUsuario();
        System.out.println("Hola " + nombreUsuario + ", hay " + QuestionBank.getPreguntas().length + " preguntas en total.");
        int numeroPreguntas = pedirNumeroPreguntas();

        do {
            String categoria = seleccionarCategoria();

            aciertos = 0;
            errores = 0;
            consecutivos = 0;
            preguntasRespondidas = 0;
            bancoPreguntas.reiniciarPreguntasUsadas();

            while (preguntasRespondidas < numeroPreguntas && bancoPreguntas.tienePreguntasSinUsar(categoria)) {
                Question pregunta = bancoPreguntas.obtenerPreguntaAleatoria(categoria);

                preguntarPregunta(pregunta);
                char respuesta = leerRespuesta();

                if (comprobarRespuesta(pregunta, respuesta)) {
                    System.out.println("¡Respuesta correcta!");
                    aciertos++;
                    consecutivos++;
                } else {
                    System.out.println("Respuesta incorrecta. La correcta era: "
                            + pregunta.obtenerRespuestaCorrecta().getOpcion());
                    errores++;
                    consecutivos = 0;
                }
                preguntasRespondidas++;
            }

            calcularPorcentaje();
            mostrarMensajeFinal();
            guardarRegistroPartida();

        } while (jugarOtraVez());

        mostrarEstadisticas();
    }

    public String pedirNombreUsuario() {
        System.out.println("¿Cómo te llamas?");
        nombreUsuario = scanner.nextLine();

        return nombreUsuario;
    }

    public int pedirNumeroPreguntas() {
        int numeroPreguntas;

        do {
            System.out.println("Elegir cantidad de preguntas (5-20)");
            numeroPreguntas = leerEntero();

            if (numeroPreguntas < 5 || numeroPreguntas > 20) {
                System.out.println("Debes responder al menos 5 preguntas y como máximo 20");
            }

        } while (numeroPreguntas < 5 || numeroPreguntas > 20);

        return numeroPreguntas;
    }

    public String seleccionarCategoria() {
        String categoria = "";
        int opcion;

        do {
            System.out.println("Selecciona una categoría:");
            System.out.println("1. Perros (" + bancoPreguntas.obtenerPreguntasPorCategoria("Perros").length + " preguntas)");
            System.out.println("2. Gatos (" + bancoPreguntas.obtenerPreguntasPorCategoria("Gatos").length + " preguntas)");
            System.out.println("3. Protectora (" + bancoPreguntas.obtenerPreguntasPorCategoria("Protectora").length + " preguntas)");

            opcion = leerEntero();

            if (opcion == 1) {
                categoria = "Perros";
            } else if (opcion == 2) {
                categoria = "Gatos";
            } else if (opcion == 3) {
                categoria = "Protectora";
            } else {
                System.out.println("Categoría no válida");
            }

        } while (opcion < 1 || opcion > 3);

        return categoria;
    }

    public void preguntarPregunta(Question pregunta) {
        System.out.println();
        System.out.println(pregunta.getEnunciado());

        for (Answer respuesta : pregunta.getRespuestas()) {
            System.out.println(respuesta.getOpcion()+ ". " + respuesta.getTexto());
        }
    }

    public char leerRespuesta() {
        String entrada;

        do {
            System.out.print("Tu respuesta (A, B o C): ");
            entrada = scanner.nextLine().toUpperCase();

            if (!validarRespuesta(entrada)) {
                System.out.println("Respuesta incorrecta; elige A, B o C");
            }
        } while (!validarRespuesta(entrada));

        return entrada.charAt(0);
    }

    public boolean validarRespuesta(String respuesta) {
        return respuesta.equals("A") || respuesta.equals("B") || respuesta.equals("C");
    }

    public boolean comprobarRespuesta(Question pregunta, char respuesta) {
        return pregunta.obtenerRespuestaCorrecta().getOpcion() == respuesta;
    }

    public double calcularPorcentaje() {
        porcentaje = (double) aciertos / preguntasRespondidas * 100;
        return porcentaje;
    }

    public void mostrarMensajeFinal() {
        String mensaje;

        if (porcentaje < 34) {
            mensaje = mensaje0a33;
        } else if (porcentaje < 67) {
            mensaje = mensaje34a66;
        } else if (porcentaje < 100) {
            mensaje = mensaje67a99;
        } else {
            mensaje = mensaje100;
        }

        System.out.println();
        System.out.println(mensaje + " (" + String.format("%.2f", porcentaje) + "%)");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Aciertos: " + aciertos + " | Errores: " + errores);
    }

    public GameRecord crearRegistroPartida() {
        return new GameRecord(nombreUsuario, LocalDateTime.now(), aciertos, errores);
    }

    public void guardarRegistroPartida() {
        registrosPartidas.add(crearRegistroPartida());
    }

    public boolean jugarOtraVez() {
        String entrada;

        do {
            System.out.print("¿Quieres jugar otra vez? (S/N): ");
            entrada = scanner.nextLine().toUpperCase();

            if (!entrada.equals("S") && !entrada.equals("N")) {
                System.out.println("Escribe S o N");
            }
        } while (!entrada.equals("S") && !entrada.equals("N"));

        return entrada.equals("S");
    }

    public void mostrarEstadisticas() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println();
        System.out.println("--- Estadísticas de las partidas ---");

        for (GameRecord registro : registrosPartidas) {
            System.out.println(registro.getNombreUsuario()
                    + " | " + registro.getFechaFinalizacion().format(formato)
                    + " | Aciertos: " + registro.getAciertos()
                    + " | Errores: " + registro.getErrores());
        }
    }

    private int leerEntero() {
        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }
}