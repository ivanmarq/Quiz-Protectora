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
    private int preguntasRespondidas = 0;
    private double porcentaje;

    private Scanner scanner = new Scanner(System.in);

    // constructores

    public QuizEngine(QuestionBank bancoPreguntas) {
        this.bancoPreguntas = bancoPreguntas;
        this.registrosPartidas = new ArrayList<>();
    }

    // metodos

    public void iniciarQuiz() {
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
            numeroPreguntas = scanner.nextInt();

            if (numeroPreguntas < 5 || numeroPreguntas > 20) {
                System.out.println("Debes responder al menos 5 preguntas o menos de 20");
            }

        } while (numeroPreguntas < 5 || numeroPreguntas > 20);

        return numeroPreguntas;
    }

    public String seleccionarCategoria() {
        String categoria = "";
        int opcion;

        do {
            System.out.println("Selecciona una categoría:");
            System.out.println("1. Perros");
            System.out.println("2. Gatos");
            System.out.println("3. Protectora");

            opcion = scanner.nextInt();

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
        System.out.println(pregunta.getEnunciado());

        for (Answer respuesta : pregunta.getRespuestas()) {
            System.out.println(respuesta.getOpcion()+ ". " + respuesta.getTexto());
        }
    }

    public char leerRespuesta() {
        char respuesta;

        do {
            System.out.println("Tu respuesta (A, B, o C): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
        }

    }

}