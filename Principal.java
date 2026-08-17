package proyectofinal;

/**
 * Clase principal que inicia la ejecución del programa del juego del Ahorcado.
 * Contiene el método main que lança la aplicación.
 */
public class Principal {

    /**
     * Método principal que inicia la aplicación.
     * Utiliza EventQueue de Swing para garantizar que la aplicación se ejecute
     * de forma segura en el hilo de eventos de Swing.
     * @param args Argumentos de línea de comandos (no utilizados en este caso).
     */
    public static void main(String args[]) {
        // Utiliza EventQueue para ejecutar la aplicación en el hilo de eventos de Swing
        java.awt.EventQueue.invokeLater(new Runnable() {

            /**
             * Método que se ejecuta cuando la aplicación está lista para iniciar.
             * Muestra un cuadro de diálogo para que el usuario ingrese su nombre
             * y crea una instancia de la ventana principal del juego.
             */
            public void run() {

                String nombreJugador = javax.swing.JOptionPane.showInputDialog(
                    null,"Ingresa tu nombre:",javax.swing.JOptionPane.QUESTION_MESSAGE);

                // Validar nombre vacío o cancelado
                if(nombreJugador == null || nombreJugador.trim().isEmpty()){

                    nombreJugador = "Jugador";
                }

                new ProyectoFinal(nombreJugador).setVisible(true);
            }

        });

    }
}