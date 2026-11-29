import java.util.Scanner;
class Main {
    public static void main(String[] args) {

        Scanner Entrada = new Scanner(System.in);
        String[] preguntas = {
            "Cual es el primer papa en la historia de ghost ?",
            "Que personaje muere en la pelicula de Rite Here Rite Now ?",
            "Con que album debuta Terzo?",
            "Con que nombre se conoce a los papas?",
            "En que año se funda ghost?",
            "Quienes fundan el ministerio?",
            "Cual es el gemelo de Copia?",
            "Por que asienden a Copia de Cardenal a papa?",
            "Cual es el primer album de ghost (siguiendo la historia)"
        };

        String[][] opciones = {
    /*1*/{"Perpetua", "Nihil", "Copia", "Primo"},
    /*2*/{"Sister", "Copia", "Terzo", "Secondo"},
    /*3*/{"Infestissumam", "Impera", "Meliora", "Opus Eponymous"},
    /*4*/{"Su nombre", "Su numero", "Papa", "Emeritus"},
    /*5*/{"1956", "1999", "1980", "1969"},
    /*6*/{"Papa Emeritus I", "Nihil y Sister Imperator", "Cardinal", "Aun no se sabe"},
    /*7*/{"Perpetua", "Secondo", "Terzo", "Primo"},
    /*8*/{"Por ser hijo de Nihil y su ayudante", "Por que asi lo decia el clero", "Por que fallecen los demas papas y no consiguen un remplazo", "Por que Nihil ya no tenia mas hijos y Sister lo recomienda"},
    /*9*/{"Opus Eponymous","Seven Inches of Satanic Panic","Satanized","Prequelle"} 
        };

        int[] correctas = {2, 1, 3, 4, 4, 2, 1, 4, 2};
        int vida = 80;
        int dano = 20;
        int puntos = 0;
        int errores = 0;
        int erroresSeguidos = 0;
        int contestadas = 0;
        String[] falladas = new String[preguntas.length];
        System.out.println("Quiz de Ghost ");
        System.out.println("Cual es tu nombre ");
        String nombre = Entrada.nextLine();
        System.out.println("Bienvenido a el quiz de ghost " + nombre);
        System.out.println("Tu vida inicial es: " + vida);

        for (int i = 0; i < preguntas.length && vida > 0; i++) {

            System.out.println("\n" + (i + 1) + ". " + preguntas[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + opciones[i][j]);
            }
            int respuesta;

            System.out.println("Selecciona una respuesta:");

            while (true) {

                if (Entrada.hasNextInt()) {

                    respuesta = Entrada.nextInt();

                    if (respuesta >= 1 && respuesta <= 4) {
                        break;
                    }

                } else {
                    Entrada.next();
                }

                System.out.println("Opcion no valida. Selecciona del 1 al 4:");
            }

            contestadas++;
            if (respuesta == correctas[i]) {

                System.out.println("Respuesta correcta,bien hecho :) ");

                puntos += 10;
                erroresSeguidos = 0;
            } else {
                System.out.println("Respuesta incorrecta, esfuerzate :( ");
                errores++;
                vida -= dano;
                erroresSeguidos++;
                falladas[errores - 1] = preguntas[i];
                System.out.println("La respuesta correcta era: "
                    + correctas[i] + ". "
                    + opciones[i][correctas[i] - 1]);
                if (erroresSeguidos == 2) {
                    System.out.println("Castigo especial plomero");
                    System.out.println("Perdiste 10 de vida adicional.");
                    vida -= 10;
                    erroresSeguidos = 0;
                       }
            }
            System.out.println("Vida restante: " + vida);
            if (vida <= 0) {
                System.out.println("\n========== GAME OVER ==========");
                System.out.println("Te quedaste sin vida :c");
            }
        }
        double porcentaje = 0;
        if (contestadas > 0) {
            porcentaje = (puntos / 10.0) * 100 / contestadas;
        }
        System.out.println("\n========== RESUMEN ==========");
        System.out.println("Participante: " + nombre);
        System.out.println("Preguntas contestadas: "
            + contestadas + " de " + preguntas.length);
        System.out.println("Aciertos: " + (contestadas - errores));
        System.out.println("Errores: " + errores);
        System.out.printf("Porcentaje: %.1f%%%n", porcentaje);
        System.out.println("Vida final: " + vida);
        if (porcentaje >= 90) {
            System.out.println("Resultado: Excelente");
        } else if (porcentaje >= 70) {
            System.out.println("Resultado: Aprobado");
        } else {
            System.out.println("Resultado: Necesitas repasar");
        }
        System.out.println("\nPreguntas que fallaste:");
        if (errores == 0) {
            System.out.println("Ninguna Excelente trabajo.");
        } else {
            for (int i = 0; i < errores; i++) {
                System.out.println("- " + falladas[i]);
            }
        }
        System.out.println("==============================");
        Entrada.close();
    }
}