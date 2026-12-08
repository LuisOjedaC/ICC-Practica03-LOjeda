package icc;

import java.util.Scanner;

/**
 * Clase que simula el funcionamiento de una contestadora telefónica
 * mediante un arreglo de objetos de tipo Mensaje.
 *
 * @author Ojeda Cruz Luis Angel.
 * @see Mensaje
 * @version 1.0
 */
public class Contestadora {

    /** Arreglo que almacena los mensajes recibidos en la contestadora. */
    private Mensaje[] mensajes;

    /**
     * Constructor por omisión. Crea una contestadora con capacidad
     * para 10 mensajes.
     */
    public Contestadora() {
        this(10);
    }

    /**
     * Constructor que crea una contestadora con capacidad para la cantidad
     * de mensajes indicada en el parámetro. Si la capacidad no es positiva,
     * se crea con capacidad para 10 mensajes.
     *
     * @param capacidad Cantidad máxima de mensajes que puede almacenar.
     */
    public Contestadora(int capacidad) {
        mensajes = (capacidad > 0) ? new Mensaje[capacidad] : new Mensaje[10];
    }

    /**
     * Agrega un objeto Mensaje en la primera casilla disponible (cuyo contenido
     * sea nulo o ya haya sido escuchado). Si no hay espacio disponible,
     * imprime un aviso en pantalla.
     *
     * @param mensaje Objeto Mensaje que se desea almacenar.
     */
    public void agregarMensaje(Mensaje mensaje) {
        boolean agregado = false;
        int i = 0;

        while (i < mensajes.length && !agregado) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = mensaje;
                agregado = true;
            }
            i++;
        }

        if (!agregado) {
            System.out.println("La Contestadora está llena!");
        }
    }

    /**
     * Muestra en pantalla el mensaje más reciente almacenado en la contestadora
     * que aún no haya sido escuchado y lo marca como escuchado. Si no existen
     * mensajes sin escuchar, lo indica en pantalla.
     */
    public void escucharMensaje() {
        boolean encontrado = false;
        int i = mensajes.length - 1;

        while (i >= 0 && !encontrado) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                System.out.println("Mensaje: " + mensajes[i].escuchar());
                encontrado = true;
            }
            i--;
        }

        if (!encontrado) {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Muestra en pantalla todos los mensajes no nulos de la contestadora que
     * no hayan sido escuchados, marcándolos como escuchados e indicando al
     * final cuántos mensajes se escucharon (o si no hay mensajes).
     */
    public void escucharMensajes() {
        int escuchados = 0;

        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                escuchados++;
                System.out.println("Mensaje " + escuchados + ": " + mensajes[i].escuchar());
            }
        }

        if (escuchados == 0) {
            System.out.println("No hay Mensajes");
        } else {
            System.out.println(escuchados + " mensaje(s) escuchados");
        }
    }

    /* Método privado auxiliar que despliega el menú principal de opciones. */
    private static void mostrarMenu() {
        System.out.println("Contestadora");
        System.out.println("1. Agregar mensaje");
        System.out.println("2. Revisar mensaje reciente");
        System.out.println("3. Revisar mensajes");
        System.out.println("4. Salir");
        System.out.print("Seleccione la opcion --> ");
    }

    /**
     * Método principal que ejecuta la simulación interactiva de la contestadora.
     *
     * @param pps Arreglo de argumentos recibidos desde la línea de comandos.
     */
    public static void main(String[] pps) {
        Contestadora contestadora = new Contestadora();
        Scanner in = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = in.nextInt();
            in.nextLine(); // Limpia el salto de línea residual del búfer

            switch (opcion) {
                case 1:
                    System.out.print("Introduce Mensaje --> ");
                    String texto = in.nextLine();
                    contestadora.agregarMensaje(new Mensaje(texto));
                    break;
                case 2:
                    contestadora.escucharMensaje();
                    break;
                case 3:
                    contestadora.escucharMensajes();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } while (opcion != 4);
    }
}
