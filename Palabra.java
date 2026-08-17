package proyectofinal;

/**
 * Clase que representa una palabra en el juego del Ahorcado.
 * Contiene la palabra secreta, su categoría, pistas y métodos para verificarla.
 */
public class Palabra {
    //--ATRIBUTOS--
    /** Texto de la palabra secreta que el jugador debe adivinar. */
    private String texto;
    
    /** Categoría a la que pertenece la palabra (Animales, Países, Objetos, Comidas). */
    private Categorias categoria;
    
    /** Pista escrita que describe la palabra para ayudar al jugador. */
    private String pista;
    
    /** Letra que se revela cuando el jugador usa una pista. */
    private String letra;


    //CONSTRUCTOR
    /**
     * Constructor de la clase Palabra.
     * Inicializa una nueva palabra con su texto, categoría y pista asociada.
     * @param texto     La palabra secreta que el jugador debe adivinar.
     * @param categoria La categoría a la que pertenece la palabra.
     * @param pista     Pista escrita que ayuda a adivinar la palabra.
     */
    public Palabra(String texto, Categorias categoria, String pista) {
        this.texto = texto;
        this.categoria = categoria;
        this.pista = pista;
        this.letra = letra;
       
    }
    /**
     * Representación en cadena de la palabra.
     * @return Cadena con el formato "Palabra: [texto]"
     */
    @Override
    public String toString() {
        return "Palabra: " + texto;
    }
    
    /**
     * Verifica si una letra está contenida en la palabra secreta.
     * Recorre todas las letras de la palabra y las compara con la letra ingresada.
     * @param letra Carácter que el jugador proponen intenta adivinar.
     * @return true si la letra existe en la palabra, false en caso contrario.
     */
    public boolean adivinarLetra(char letra){
        //recorremos todas las letras del atributo texto y comparamos con la letra ingresada 
        for(char L : this.texto.toCharArray()){
            if(L == letra){
                
                return true;
            }
            //No ponemos un else para retornar false, por que no termina el recorrido del FOR
        }
        //Si despues de recorrer todas las letras no la encontro retorna false
        return false;
        
    }
    /**
     * Obtiene el texto de la palabra secreta.
     * @return Cadena con la palabra a adivinar.
     */
    public String getPalabra() {
        return texto;
    }
    //Pistas
    
    /**
     * Obtiene la pista escrita asociada a la palabra.
     * @return Cadena con la descripción o pista de la palabra.
     */
    public String getpistaEscrita(){
        return this.pista;
    }
    /**
     * Obtiene la categoría de la palabra.
     * @return Cadena con el nombre de la categoría en forma de texto.
     */
    public String getpistaCategoria(){
        return this.categoria.toString();
    }
    /**
     * Obtiene una letra revelada de la palabra.
     * Útil cuando el jugador usa una pista.
     * @return Cadena con la letra revelada.
     */
    public String getrevelarLetra(){
        return this.letra;
    }
    
}
