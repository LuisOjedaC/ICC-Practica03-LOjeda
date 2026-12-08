package icc;

/**
 * Clase que modela un mensaje telefónico almacenado en una contestadora.
 * Permite guardar el texto del mensaje y registrar si ya fue escuchado.
 *
 * @author Ojeda Cruz Luis Angel. 
 * @version 1.0
 */
public class Mensaje {

    /** Cadena donde se guarda el contenido del mensaje. */
    private String contenido;

    /** Indica si el mensaje ya fue escuchado (true) o no (false). */
    private boolean escuchado;

    /**
     * Constructor por omisión. Crea un mensaje con contenido vacío
     * y marcado como no escuchado (false).
     */
    public Mensaje() {
        this("");
    }

    /**
     * Constructor que recibe el contenido de un mensaje y deja
     * el atributo escuchado en false.
     *
     * @param contenido Cadena con el texto del mensaje.
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Constructor de copia. Crea un nuevo mensaje con el mismo estado
     * que el mensaje recibido como parámetro.
     *
     * @param mensaje Objeto Mensaje que se tomará como base.
     */
    public Mensaje(Mensaje mensaje) {
        this.contenido = mensaje.contenido;
        this.escuchado = mensaje.escuchado;
    }

    /**
     * Método inspector o de acceso que devuelve el contenido del mensaje
     * sin alterar su estado de lectura.
     *
     * @return String Contenido actual del mensaje.
     */
    public String obtenerContenido() {
        return contenido;
    }

    /**
     * Método inspector o de acceso que devuelve el valor del atributo escuchado.
     *
     * @return boolean true si el mensaje ya fue escuchado, false en otro caso.
     */
    public boolean obtenerEscuchado() {
        return escuchado;
    }

    /**
     * Método modificador para cambiar el contenido del mensaje.
     *
     * @param contenido Nuevo texto del mensaje.
     */
    public void asignarContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Método modificador para cambiar el estado del atributo escuchado.
     *
     * @param escuchado Nuevo valor booleano para el estado de lectura.
     */
    public void asignarEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Devuelve el cuerpo del mensaje y cambia el valor de escuchado a true.
     *
     * @return String Cadena con el contenido del mensaje.
     */
    public String escuchar() {
        escuchado = true;
        return contenido;
    }

    /**
     * Verifica el valor actual del booleano escuchado.
     *
     * @return boolean true si el mensaje ya fue escuchado, false en caso contrario.
     */
    public boolean fueEscuchado() {
        return escuchado;
    }
}
