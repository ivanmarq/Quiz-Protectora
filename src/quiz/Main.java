package quiz;

public class Main {

    public static void main(String[] args) {
        iniciarJuego();
    }

    public static void iniciarJuego() {
        QuestionBank banco = new QuestionBank();
        QuizEngine motor = new QuizEngine(banco);
        motor.iniciarQuiz();
    }
}