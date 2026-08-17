package proyectofinal;

/**
 * Clase que representa al jugador del juego del Ahorcado.
 * Gestiona el nombre del jugador, sus vidas, su puntuación máxima y las pistas disponibles.
 */
public class Jugador {
    //--ATRIBUTOS--
    
    /** Nombre del jugador que participa en el juego. */
    private String nombre;
    
    /** Número de vidas restantes del jugador. Comienza en 7. */
    private int vidas;
    
    /** Puntuación máxima (record) alcanzada por el jugador. Comienza en 0. */
    private int record;
    
    /** Número de pistas disponibles para usar. Comienza en 3. */
    private int pistasDisponibles;
    
    
    //--METODOS--
    
    //--CONTRUCTOR--

    /**
     * Constructor de la clase Jugador.
     * Inicializa un nuevo jugador con su nombre, configura las vidas en 7,
     * el record en 0 y las pistas disponibles en 3.
     * @param nombre Nombre del jugador que participará en el juego.
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.vidas = 7;
        this.record = 0;
        this.pistasDisponibles = 3;
    }
    
    /**
     * Reduce una vida al jugador cuando adivina una letra incorrecta.
     * Verifica que las vidas sean mayores a 0 antes de restar.
     */
    public void perderVida(){
        if(this.vidas <= 0){
            return;
        }
        
        this.vidas--; // Se resta 1 al número de vidas
    }
    
    /**
     * Obtiene el número de vidas restantes del jugador.
     * @return Entero con la cantidad de vidas actuales.
     */
    public int getVidas() {
        return vidas;
    }
    
    /**
     * Reinicia las vidas del jugador al valor inicial (7).
     * Se utiliza al comenzar una nueva palabra o un nuevo juego.
     */
    public void reiniciarVidas() {
        this.vidas = 7;
    }
    
    /**
     * Obtiene el nombre del jugador.
     * @return Cadena con el nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Representación en cadena de la información del jugador.
     * Muestra el nombre, vidas, record y pistas disponibles.
     * @return Cadena con los datos del jugador en formato legible.
     */
    /**
     * Obtiene el record actual del jugador.
     * @return El record más alto alcanzado.
     */
    public int getRecord() {
       return record;
    }
    @Override
    public String toString() {
        return "Info del Jugador " + nombre + ": {vidas=" + vidas + ", record=" + record + ", pistasDisponibles=" + pistasDisponibles + '}';
    }  
}