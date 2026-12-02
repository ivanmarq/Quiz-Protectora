package quiz;

import java.util.Random;
import java.util.ArrayList;

public class QuestionBank {
    private static Question[] preguntas;
    private static final int MIN_PREGUNTAS_CATEGORIA = 20;
    private Random random = new Random();

    //constructor

    public QuestionBank() {
        cargarPreguntas();
    }

    //metodo

    public void cargarPreguntas() {
        preguntas = new Question[3 * MIN_PREGUNTAS_CATEGORIA];
        // ---------- PERROS (0-19) ----------
        preguntas[0] = crearPregunta("¿Cada cuánto hay que sacar a pasear a un perro?", "Perros",
                "Una vez a la semana", "Todos los días", "Solo cuando ladra", 'B');
        preguntas[1] = crearPregunta("¿Cuál de estos alimentos es peligroso para los perros?", "Perros",
                "El chocolate", "El arroz cocido", "La zanahoria", 'A');
        preguntas[2] = crearPregunta("¿Qué debe tener siempre a su alcance un perro?", "Perros",
                "Café", "Leche con azúcar", "Agua fresca", 'C');
        preguntas[3] = crearPregunta("¿Qué es el microchip de un perro?", "Perros",
                "Un juguete", "Un identificador que se coloca bajo la piel", "Un tipo de comida", 'B');
        preguntas[4] = crearPregunta("¿Cuándo debe ir un perro al veterinario?", "Perros",
                "Para revisiones y vacunas periódicas", "Solo cuando ya está muy enfermo",
                "Nunca, los perros no se enferman", 'A');
        preguntas[5] = crearPregunta("¿Qué hay que hacer con las cacas del perro en la calle?", "Perros",
                "Dejarlas, se secan solas", "Esconderlas bajo un coche",
                "Recogerlas con una bolsa y tirarlas a la papelera", 'C');
        preguntas[6] = crearPregunta("¿Cuál es la mejor forma de educar a un perro?", "Perros",
                "Con premios y paciencia", "Gritándole", "Pegándole", 'A');
        preguntas[7] = crearPregunta("¿Cuántas horas duerme al día un perro adulto?", "Perros",
                "Unas 4 horas", "Unas 8 horas", "Entre 12 y 14 horas", 'C');
        preguntas[8] = crearPregunta("¿Se puede dejar a un perro dentro de un coche cerrado en verano?", "Perros",
                "No, puede sufrir un golpe de calor", "Sí, si dejas la ventana abierta",
                "Sí, si es solo un rato", 'A');
        preguntas[9] = crearPregunta("¿Para qué sirve la correa?", "Perros",
                "Para castigar al perro", "Para mantenerlo seguro en la calle", "Solo es decoración", 'B');
        preguntas[10] = crearPregunta("Si encuentras un perro perdido con collar, ¿qué haces?", "Perros",
                "Me lo llevo a casa sin avisar", "Lo dejo en la calle",
                "Intento localizar a su dueño (chapa, microchip)", 'C');
        preguntas[11] = crearPregunta("¿Cada cuánto conviene cepillar a un perro de pelo largo?", "Perros",
                "Una vez al año", "Varias veces por semana", "Nunca", 'B');
        preguntas[12] = crearPregunta("¿Cuánto dura el compromiso de tener un perro?", "Perros",
                "Unas semanas", "Unos meses", "Toda su vida, muchos años", 'C');
        preguntas[13] = crearPregunta("¿Qué es socializar a un perro?", "Perros",
                "Enseñarle a convivir con personas y otros animales", "Dejarlo siempre solo",
                "Hacer que duerma mucho", 'A');
        preguntas[14] = crearPregunta("¿Qué puede indicar que un perro tiene miedo?", "Perros",
                "Mueve la cola relajado", "Esconde la cola entre las patas", "Te trae su pelota", 'B');
        preguntas[15] = crearPregunta("¿Con qué se le limpian los dientes a un perro?", "Perros",
                "Con pasta de dientes de personas", "Con agua y sal", "Con pasta específica para perros", 'C');
        preguntas[16] = crearPregunta("¿Qué debes hacer antes de acariciar a un perro desconocido?", "Perros",
                "Abrazarlo", "Pedir permiso a su dueño", "Taparle los ojos", 'B');
        preguntas[17] = crearPregunta("Además de la comida, ¿qué gastos tiene un perro?", "Perros",
                "Veterinario, vacunas y antiparasitarios", "Ninguno más", "Solo juguetes", 'A');
        preguntas[18] = crearPregunta("¿Cómo debe ser la comida de un perro?", "Perros",
                "Los restos de la comida de la familia", "Adecuada a su edad y tamaño",
                "Dulces y golosinas", 'B');
        preguntas[19] = crearPregunta("Si tu perro ladra mucho al quedarse solo, ¿qué haces?", "Perros",
                "Lo castigo", "Lo dejo atado",
                "Le ayudo poco a poco a quedarse solo y pido consejo a un educador", 'C');

        // ---------- GATOS (20-39) ----------
        preguntas[20] = crearPregunta("¿Qué necesita siempre un gato en casa?", "Gatos",
                "Un arenero limpio", "Un cubo de agua sucia", "Una jaula", 'A');
        preguntas[21] = crearPregunta("¿Cuál de estos alimentos es peligroso para los gatos?", "Gatos",
                "Pienso para gatos", "La cebolla", "Pollo cocido sin sal", 'B');
        preguntas[22] = crearPregunta("¿Cada cuánto hay que limpiar el arenero?", "Gatos",
                "Una vez al mes", "Cada seis meses", "Todos los días", 'C');
        preguntas[23] = crearPregunta("¿Por qué rasca un gato los muebles?", "Gatos",
                "Para afilarse las uñas y marcar su territorio", "Porque siempre está enfadado",
                "Por maldad", 'A');
        preguntas[24] = crearPregunta("¿Es buena idea darle leche de vaca a un gato adulto?", "Gatos",
                "Sí, es su comida principal", "No, a muchos les sienta mal", "Sí, siempre", 'B');
        preguntas[25] = crearPregunta("¿Para qué sirve esterilizar a un gato?", "Gatos",
                "Para cortarle las uñas", "Para bañarlo",
                "Para evitar camadas no deseadas", 'C');
        preguntas[26] = crearPregunta("¿Qué suele significar que un gato ronronee?", "Gatos",
                "Suele estar a gusto, aunque a veces ronronea por nervios o dolor",
                "Que quiere pelear", "Que siempre tiene hambre", 'A');
        preguntas[27] = crearPregunta("Si tu gato se esconde mucho y deja de comer, ¿qué haces?", "Gatos",
                "Lo ignoro", "Lo llevo al veterinario", "Le grito", 'B');
        preguntas[28] = crearPregunta("¿Dónde es más seguro que viva un gato?", "Gatos",
                "En casa, con ventanas y balcones protegidos", "Siempre en la calle",
                "Atado en el balcón", 'A');
        preguntas[29] = crearPregunta("¿Cuántas horas duerme al día un gato?", "Gatos",
                "Unas 2 horas", "Unas 6 horas", "Entre 12 y 16 horas", 'C');
        preguntas[30] = crearPregunta("¿Qué juguete es más seguro para un gato?", "Gatos",
                "Cañas con plumas y pelotitas", "Bolsas de plástico", "Cuerdas largas sin vigilar", 'A');
        preguntas[31] = crearPregunta("¿Por qué conviene cepillar a un gato?", "Gatos",
                "Para hacerle daño", "Para quitar pelo muerto y evitar bolas de pelo",
                "No hace falta nunca", 'B');
        preguntas[32] = crearPregunta("¿Cómo debe ser el agua de un gato?", "Gatos",
                "Solo una vez al día", "Fresca, limpia y siempre disponible", "Con azúcar", 'B');
        preguntas[33] = crearPregunta("¿Cuándo debe vacunarse un gato?", "Gatos",
                "Nunca", "Solo si sale a la calle",
                "Según el calendario que indique su veterinario", 'C');
        preguntas[34] = crearPregunta("¿Qué indica un gato que camina con la cola hacia arriba?", "Gatos",
                "Está enfadado", "Está saludando de forma amistosa", "Tiene miedo", 'B');
        preguntas[35] = crearPregunta("¿Hay que castigar a un gato gritándole o pegándole?", "Gatos",
                "Sí, así aprende rápido", "Solo si araña",
                "No, hay que usar premios y paciencia", 'C');
        preguntas[36] = crearPregunta("Si encuentras un gatito solo en la calle, ¿qué haces?", "Gatos",
                "Compruebo que esté bien y pido ayuda a una protectora o veterinario",
                "Lo dejo donde está", "Lo meto en una caja y me olvido", 'A');
        preguntas[37] = crearPregunta("¿Qué es el microchip de un gato?", "Gatos",
                "Una vacuna", "Un identificador bajo la piel con los datos del dueño",
                "Un collar con luces", 'B');
        preguntas[38] = crearPregunta("¿Cuántos años puede vivir un gato bien cuidado?", "Gatos",
                "1 o 2 años", "3 a 5 años", "Más de 12 o 15 años", 'C');
        preguntas[39] = crearPregunta("¿Qué pasa si abandonas a tu gato?", "Gatos",
                "Vive feliz en la calle", "Se las apaña perfectamente",
                "Sufre graves peligros y abandonar animales es ilegal", 'C');

        // ---------- PROTECTORA (40-59) ----------
        preguntas[40] = crearPregunta("¿Qué es una protectora de animales?", "Protectora",
                "Una tienda de mascotas",
                "Una organización que rescata, cuida y da en adopción animales abandonados",
                "Un zoo", 'B');
        preguntas[41] = crearPregunta("¿Qué es mejor, comprar o adoptar?", "Protectora",
                "Comprar siempre", "Da igual",
                "Adoptar, así das un hogar a un animal que lo necesita", 'C');
        preguntas[42] = crearPregunta("¿Por qué se abandonan muchos animales?", "Protectora",
                "Se compran sin pensar y luego no se pueden atender", "Porque se van solos",
                "Porque les gusta la calle", 'A');
        preguntas[43] = crearPregunta("¿Qué debes pensar antes de adoptar?", "Protectora",
                "Si podré cuidarlo toda su vida (tiempo, dinero y espacio)", "Nada, es solo ir a por él",
                "De qué color lo quiero", 'A');
        preguntas[44] = crearPregunta("¿Es buena idea regalar una mascota por sorpresa?", "Protectora",
                "Sí, siempre", "No, adoptar es una decisión que debe pensar toda la familia",
                "Sí, si es un cachorro", 'B');
        preguntas[45] = crearPregunta("¿Qué significa abandonar a un animal?", "Protectora",
                "Dejarlo con un familiar", "Llevarlo a una protectora",
                "Dejarlo en la calle o en cualquier sitio sin cuidados", 'C');
        preguntas[46] = crearPregunta("¿Qué suele hacerse a los animales antes de ser adoptados?", "Protectora",
                "Nada", "Revisión veterinaria, vacunas, chip y, a menudo, esterilización",
                "Solo bañarlos", 'B');
        preguntas[47] = crearPregunta("¿Cómo puedes ayudar a una protectora sin adoptar?", "Protectora",
                "Siendo voluntario, donando comida o apadrinando", "No se puede ayudar",
                "Solo pagando mucho dinero", 'A');
        preguntas[48] = crearPregunta("¿Qué es apadrinar a un animal?", "Protectora",
                "Cambiarle el nombre", "Llevártelo a casa",
                "Ayudar económicamente a sus cuidados mientras sigue en la protectora", 'C');
        preguntas[49] = crearPregunta("¿Qué es una casa de acogida?", "Protectora",
                "Una casa donde un animal vive temporalmente hasta ser adoptado", "Una tienda",
                "Un hospital", 'A');
        preguntas[50] = crearPregunta("¿Para qué sirve esterilizar a los animales?", "Protectora",
                "Evita camadas no deseadas y reduce el abandono", "Para castigarlos",
                "Para que sean peores", 'A');
        preguntas[51] = crearPregunta("¿Cuánto tarda un animal adoptado en adaptarse a su nueva casa?", "Protectora",
                "Un día", "Nunca se adapta",
                "Puede necesitar días o semanas, hay que tener paciencia", 'C');
        preguntas[52] = crearPregunta("¿Los animales de las protectoras son \"defectuosos\"?", "Protectora",
                "Sí, por eso los dejaron",
                "No, la mayoría son cariñosos y solo necesitan una oportunidad",
                "Sí, todos son agresivos", 'B');
        preguntas[53] = crearPregunta("¿Qué es un criadero ilegal?", "Protectora",
                "Un lugar que cría animales sin cuidados adecuados solo para venderlos",
                "Una protectora", "Una clínica veterinaria", 'A');
        preguntas[54] = crearPregunta("¿Quién es responsable de un animal adoptado?", "Protectora",
                "La protectora", "El vecino",
                "La persona que lo adopta, durante toda su vida", 'C');
        preguntas[55] = crearPregunta("¿Es legal abandonar a un animal?", "Protectora",
                "Sí", "No, es ilegal y está sancionado", "Solo si es pequeño", 'B');
        preguntas[56] = crearPregunta("Si adoptas un animal con microchip, ¿qué hay que hacer?", "Protectora",
                "Actualizar los datos a nombre del nuevo dueño", "Quitárselo", "Nada", 'A');
        preguntas[57] = crearPregunta("Si un animal adoptado tiene problemas de conducta, ¿qué haces?", "Protectora",
                "Lo abandono", "Pido ayuda a la protectora o a un educador", "Lo castigo", 'B');
        preguntas[58] = crearPregunta("¿Cómo pueden ayudar los niños a los animales?", "Protectora",
                "No pueden", "Haciendo ruido",
                "Tratándolos con respeto y explicando a otros por qué adoptar", 'C');
        preguntas[59] = crearPregunta("¿Cuál es una buena razón para adoptar?", "Protectora",
                "Que esté de moda esa raza", "Quiero un compañero y puedo cuidarlo toda su vida",
                "Que sea barato", 'B');
    }
    private Question crearPregunta(String enunciado, String categoria, String textoA, String textoB, String textoC, char correcta) {
        Answer[] respuestas = {
                new Answer(textoA, 'A', correcta == 'A'),
                new Answer(textoB, 'B', correcta == 'B'),
                new Answer(textoC, 'C', correcta == 'C')
        };
        return new Question(enunciado, categoria, respuestas);
    }

    public Question obtenerPreguntaAleatoria(String categoria) {
        ArrayList<Question> disponibles = new ArrayList<>();

        for (Question pregunta : preguntas) {
            if (pregunta.getCategoria().equals(categoria) && !pregunta.isUsada()) {
                disponibles.add(pregunta);
            }
        }

        if (disponibles.isEmpty()) {
            return null;
        }

        Question elegida = disponibles.get(random.nextInt(disponibles.size()));
        elegida.setUsada(true);
        return elegida;
    }

    public Question[] obtenerPreguntasPorCategoria(String categoria) {
        ArrayList<Question> resultado = new ArrayList<>();

        for (Question pregunta : preguntas) {
            if (pregunta.getCategoria().equals(categoria)) {
                resultado.add(pregunta);
            }
        }

        return resultado.toArray(new Question[0]);
    }

    public boolean tienePreguntasSinUsar(String categoria) {
        for (Question pregunta : preguntas) {
            if (pregunta.getCategoria().equals(categoria) && !pregunta.isUsada()) {
                return true;
            }
        }
        return false;
    }

    public void reiniciarPreguntasUsadas() {
        for (Question pregunta : preguntas) {
            pregunta.setUsada(false);
        }
    }

    //getters

    public static Question[] getPreguntas() {
        return preguntas;
    }
}