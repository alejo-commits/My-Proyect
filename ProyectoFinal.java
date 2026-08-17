package proyectofinal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Image;

/**
 * Clase que representa la ventana principal del juego del Ahorcado.
 * Gestiona la interfaz gráfica del juego utilizando Swing.
 * Muestra el tablero de juego, las letras, los puntos, las vidas y las imágenes del muñeco.
 * @author alejo
 */
public class ProyectoFinal extends javax.swing.JFrame {
    
    
    /** Logger para registrar eventos y errores en la aplicación. */
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProyectoFinal.class.getName());

    /** Instancia del juego del Ahorcado que contiene la lógica del游戏. */
    Ahorcado juego = new Ahorcado("Alejo");
    
    private int numeroPalabra = 1;
    
    /** Etiqueta para mostrar la cabeza del muñeco en el dibujo. */
    private JLabel cabeza;
    
    /** Etiqueta para mostrar el torso del muñeco en el dibujo. */
    private JLabel torso;
    
    /** Etiqueta para mostrar el brazo derecho del muñeco en el dibujo. */
    private JLabel brazoD;
    
    /** Etiqueta para mostrar el brazo izquierdo del muñeco en el dibujo. */
    private JLabel brazoI;
    
    /** Etiqueta para mostrar la pierna derecha del muñeco en el dibujo. */
    private JLabel piernaD;
    
    /** Etiqueta para mostrar la pierna izquierda del muñeco en el dibujo. */
    private JLabel piernaI;
    
    /** Etiqueta para mostrar la cuerda del ahorcado en el dibujo. */
    private JLabel cuerda;
    
    /**
     * Constructor por defecto de la clase ProyectoFinal.
     * Inicializa los componentes de la interfaz y crea un jugador con nombre predeterminado.
     */
    public ProyectoFinal() {

        initComponents();
        
        lblDibujo.setLayout(null);

        juego = new Ahorcado("Jugador");

        lblNombre.setText("");

        lblguiones.setText(juego.mostrarPalabra());

        lblPuntos.setText("" + juego.getPuntos());

        lblVidas.setText(juego.getVidas() + "/7");
        
        
        actualizarImagen();

        setLocationRelativeTo(null);
    }
    
    /**
     * Constructor que inicializa la ventana con el nombre del jugador.
     * Configura la interfaz gráfica, carga las imágenes del muñeco y establece el nombre del jugador.
     * @param nombreJugador Nombre del jugador que participará en el juego.
     */
    public ProyectoFinal(String nombreJugador) {

        initComponents();
        
        lblDibujo.setLayout(null);

        juego = new Ahorcado(nombreJugador);

        lblNombre.setText(nombreJugador);

        lblguiones.setText(juego.mostrarPalabra());

        lblPuntos.setText("" + juego.getPuntos());

        lblVidas.setText(juego.getVidas() + "/7");
        
        lblPistausadas.setText(juego.getPistasUsadas() + "/3");
        
        lblContador.setText("Palabra: " + numeroPalabra + "/200");
        
        actualizarImagen();
        
        // Crear las partes del cuerpo del muñeco para el juego
        cabeza = crearParte("/imagenes/cabeza.png", 130, 60, 60, 60);

        torso = crearParte("/imagenes/torso.png",   135, 115, 44, 60);

        brazoD = crearParte("/imagenes/brazoD.png", 103, 113, 33, 80);

        brazoI = crearParte("/imagenes/brazoI.png", 178, 105, 35, 80);

        piernaD = crearParte("/imagenes/piernaD.png", 78, 174, 83, 78);

        piernaI = crearParte("/imagenes/piernaI.png", 160, 174, 86, 78);
        
        // Crear la imagen de la cuerda del ahorcado
        cuerda = crearParte("/imagenes/cuerda.jpeg", 0, 0, 300, 300);

        setLocationRelativeTo(null);
    }
       /**
     * Procesa la letra ingresada por el jugador y actualiza la interfaz gráfica.
     * Verifica si la letra es correcta, actualiza el dibujo del ahorcado según los errores,
     * actualiza los puntos, vidas y verifica si el jugador ganó o perdió.
     * @param letra Letra que el jugador ha seleccionado para adivinar.
     * @param boton Botón asociado a la letra que se deshabilita después de ser usada.
     */
    private void jugarLetra(char letra, javax.swing.JButton boton){

        // Guardar las vidas actuales antes de verificar la letra
        int vidasAntes = juego.getVidas();

        // Verificar si la letra está en la palabra
        juego.verificarLetra(letra);

        // Obtener las vidas después de verificar
        int vidasDespues = juego.getVidas();

        // Si el número de vidas disminuyó, significa que la letra era incorrecta
        if(vidasDespues < vidasAntes){

            // Calcular cuántos errores lleva el jugador
            int errores = 7 - vidasDespues;

            // Actualizar el dibujo del ahorcado según los errores
            actualizarAhorcado(errores);

        } else {
            // La letra era correcta, mostrar mensaje de éxito
            lblMensajep.setText("¡Letra correcta!");
            lblMensajep.setForeground(java.awt.Color.GREEN);
        }

        // Deshabilitar el botón para que no pueda usarse de nuevo
        boton.setEnabled(false);

        // Actualizar la etiqueta con la palabra (guiones y letras reveladas)
        lblguiones.setText(juego.mostrarPalabra());

        // Actualizar los puntos en la interfaz
        lblPuntos.setText("" + juego.getPuntos());

        // Actualizar las vidas en la interfaz
        lblVidas.setText(juego.getVidas() + "/7");

        // Actualizar las pistas usadas en la interfaz
        lblPistausadas.setText(juego.getPistasUsadas() + "/3");
 
        // VALIDAR SI EL JUGADOR GANÓ
        // Si no hay guiones bajos, significa que adivinó toda la palabra
        if(!juego.mostrarPalabra().contains("_")){
            
            juego.sumarPuntos(juego.getVidas() * 20); // Bono por completar la palabra
            lblPuntos.setText("" + juego.getPuntos());

            // Mostrar cuadro de diálogo con opción de continuar o salir
            int opcion = javax.swing.JOptionPane.showOptionDialog(
                this,
                "¡Felicidades, ganaste!",
                "GANASTE",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.INFORMATION_MESSAGE,
                null,
                new Object[]{"Continuar jugando", "Salir"},
                "Continuar jugando"
            );

            if(opcion == 0){
                // Si eligió continuar,pasar a la siguiente ronda
                siguienteRonda();

            } else {
                // Si eligió salir, cerrar la aplicación
                System.exit(0);

            }
        }

        // VALIDAR SI EL JUGADOR PERDIÓ
        // Si no le quedan vidas, perdió el juego
        if(juego.getVidas() <= 0){

            // Mostrar cuadro de diálogo con la palabra oculta
            int opcion = javax.swing.JOptionPane.showOptionDialog(
                this,
                "Perdiste :( \nLa palabra era: " + juego.PalabraOculta(),
                "GAME OVER",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.ERROR_MESSAGE,
                null,
                new Object[]{"Reiniciar", "Salir"},
                "Reiniciar"
            );

            if(opcion == 0){
                // Si eligió reiniciar,pasar a la siguiente ronda
                siguienteRonda();

            } else {
                // Si eligió salir, cerrar la aplicación
                System.exit(0);

            }
        }
    }
        /**
     * Inicializa una nueva ronda del juego con una palabra diferente.
     * Reinicia el juego, limpia la interfaz y reactiva todos los botones del teclado.
     */
    private void siguienteRonda(){

        // Seleccionar una nueva palabra aleatoria
        juego.nuevaPalabra();  
        juego.reiniciarPistas();
        
        numeroPalabra++;
        lblContador.setText("Palabra: " + numeroPalabra + "/200");
        // Actualizar la imagen de fondo
        actualizarImagen();
        
        // Mostrar los nuevos guiones de la palabra
        lblguiones.setText(juego.mostrarPalabra());
        
        // Actualizar las vidas
        lblVidas.setText(juego.getVidas()+ "/7");
        
        // Actualizar las pistas
        lblPistausadas.setText(juego.getPistasUsadas() + "/3");
        
        // Limpiar las etiquetas de pistas y mensajes
        lblPistas.setText("");
        lblCategoria.setText("");
        lblMensajep.setText("");
        
        // Ocultar todas las partes del dibujo del ahorcado
        cabeza.setVisible(false);
        torso.setVisible(false);
        brazoD.setVisible(false);
        brazoI.setVisible(false);
        piernaD.setVisible(false);
        piernaI.setVisible(false);
        cuerda.setVisible(false);

        // Reactivar todos los botones del teclado para que el jugador pueda usarlos
        A.setEnabled(true);
        B.setEnabled(true);
        C.setEnabled(true);
        D.setEnabled(true);
        E.setEnabled(true);
        F.setEnabled(true);
        G.setEnabled(true);
        H.setEnabled(true);
        I.setEnabled(true);
        J.setEnabled(true);
        K.setEnabled(true);
        L.setEnabled(true);
        M.setEnabled(true);
        N.setEnabled(true);
        Ñ.setEnabled(true);
        O.setEnabled(true);
        P.setEnabled(true);
        Q.setEnabled(true);
        R.setEnabled(true);
        S.setEnabled(true);
        T.setEnabled(true);
        U.setEnabled(true);
        V.setEnabled(true);
        W.setEnabled(true);
        X.setEnabled(true);
        Y.setEnabled(true);
        Z.setEnabled(true);
    }
    
    /**
     * Actualiza la imagen de fondo del panel de dibujo.
     * Carga la imagen "/imagenes/fondo.png" y la escala al tamaño del panel.
     */
    private void actualizarImagen(){

        // Ruta de la imagen de fondo
        String imagen = "/imagenes/fondo.png";

        // Obtener la URL de la imagen desde los recursos
        java.net.URL imgURL = getClass().getResource(imagen);

        // Si la imagen existe, cargarla y escalarla
        if(imgURL != null){

            ImageIcon icono = new ImageIcon(imgURL);

            // Escalar la imagen al tamaño deseado (300x300)
            Image img = icono.getImage().getScaledInstance(
                300,
                300,
                Image.SCALE_SMOOTH
            );

            // Establecer la imagen en la etiqueta del dibujo
            lblDibujo.setIcon(new ImageIcon(img));
        }
    }
    
    /**
     * Crea una etiqueta (JLabel) con una imagen para representar una parte del cuerpo.
     * Configura la posición, tamaño y visibilidad inicial de la etiqueta.
     * @param ruta Ruta del recurso de imagen.
     * @param x Coordenada X de la posición de la etiqueta.
     * @param y Coordenada Y de la posición de la etiqueta.
     * @param w Ancho de la imagen.
     * @param h Alto de la imagen.
     * @return JLabel con la imagen configurada, o una etiqueta vacía si no se encontró la imagen.
     */
    private JLabel crearParte(String ruta, int x, int y, int w, int h){

        // Obtener la URL de la imagen desde los recursos
        java.net.URL url = getClass().getResource(ruta);

        // Si no se encontró la imagen, retornar una etiqueta vacía
        if(url == null){

            return new JLabel();
        }

        // Crear el icono con la imagen
        ImageIcon icon = new ImageIcon(url);

        // Escalar la imagen al tamaño especificado
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);

        // Crear la etiqueta con la imagen escalada
        JLabel label = new JLabel(new ImageIcon(img));

        // Ocultar inicialmente la parte del cuerpo
        label.setVisible(false);

        // Agregar la etiqueta al panel de dibujo y configurar su posición y tamaño
        lblDibujo.add(label);
        label.setBounds(x, y, w, h);
        

        // Retornar la etiqueta creada
        return label;

    }
    
    /**
     * Actualiza el dibujo del ahorcado mostrando las partes del cuerpo según los errores.
     * Cada error revela una nueva parte del muñeco (cuerda, cabeza, torso, brazos, piernas).
     * @param errores Número de errores cometidos por el jugador (1-7).
     */
    private void actualizarAhorcado(int errores){

        // Seleccionar qué parte del cuerpo mostrar según el número de errores
        switch(errores){
            // Error 1: Mostrar la cuerda
            case 1:
                cuerda.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;
            
            // Error 2: Mostrar la cabeza
            case 2:
                cabeza.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;

            // Error 3: Mostrar el torso
            case 3:
                torso.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;

            // Error 4: Mostrar el brazo izquierdo
            case 4:
                brazoI.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;

            // Error 5: Mostrar el brazo derecho
            case 5:
                brazoD.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;

            // Error 6: Mostrar la pierna derecha
            case 6:
                piernaD.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;

            // Error 7: Mostrar la pierna izquierda (último error = perdido)
            case 7:
                piernaI.setVisible(true);
                lblMensajep.setText("Letra incorrecta");
                lblMensajep.setForeground(java.awt.Color.RED);
                break;
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpJugador = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        lblPuntos = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblVidas = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        A = new javax.swing.JButton();
        C = new javax.swing.JButton();
        D = new javax.swing.JButton();
        E = new javax.swing.JButton();
        F = new javax.swing.JButton();
        G = new javax.swing.JButton();
        H = new javax.swing.JButton();
        I = new javax.swing.JButton();
        J = new javax.swing.JButton();
        K = new javax.swing.JButton();
        L = new javax.swing.JButton();
        M = new javax.swing.JButton();
        N = new javax.swing.JButton();
        O = new javax.swing.JButton();
        Ñ = new javax.swing.JButton();
        P = new javax.swing.JButton();
        Q = new javax.swing.JButton();
        R = new javax.swing.JButton();
        S = new javax.swing.JButton();
        T = new javax.swing.JButton();
        U = new javax.swing.JButton();
        V = new javax.swing.JButton();
        W = new javax.swing.JButton();
        X = new javax.swing.JButton();
        Y = new javax.swing.JButton();
        Z = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        B = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        lblPistas = new javax.swing.JLabel();
        lblCategoria = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblMensajep = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        lblPistausadas = new javax.swing.JLabel();
        btnReiniciar = new javax.swing.JButton();
        lblDibujo = new javax.swing.JLabel();
        lblguiones = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        btnCategoria = new javax.swing.JButton();
        btnPista = new javax.swing.JButton();
        btnRevelar = new javax.swing.JButton();
        PISTAS = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        lblContador = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Juego del Ahorcado");
        setAutoRequestFocus(false);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setFocusTraversalPolicyProvider(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jpJugador.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel6.setText("JUGADOR");

        lblNombre.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre.setToolTipText("");

        javax.swing.GroupLayout jpJugadorLayout = new javax.swing.GroupLayout(jpJugador);
        jpJugador.setLayout(jpJugadorLayout);
        jpJugadorLayout.setHorizontalGroup(
            jpJugadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpJugadorLayout.createSequentialGroup()
                .addContainerGap(64, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(61, 61, 61))
            .addGroup(jpJugadorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jpJugadorLayout.setVerticalGroup(
            jpJugadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpJugadorLayout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jpJugador, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 200, 180, 60));

        jPanel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblPuntos.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblPuntos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel11.setText("PUNTOS");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(jLabel11)
                .addContainerGap(67, Short.MAX_VALUE))
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPuntos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPuntos, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        getContentPane().add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 270, 180, 60));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("AHORCADO");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, -1, -1));

        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel7.setText("VIDAS");

        lblVidas.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblVidas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(73, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(71, 71, 71))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblVidas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblVidas, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        getContentPane().add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 60, 180, 60));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        A.setBackground(new java.awt.Color(255, 255, 255));
        A.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        A.setForeground(new java.awt.Color(0, 0, 0));
        A.setText("A");
        A.setToolTipText("");
        A.addActionListener(this::AActionPerformed);
        jPanel1.add(A, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 66, -1));

        C.setBackground(new java.awt.Color(255, 255, 255));
        C.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        C.setForeground(new java.awt.Color(0, 0, 0));
        C.setText("C");
        C.addActionListener(this::CActionPerformed);
        jPanel1.add(C, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 20, 66, -1));

        D.setBackground(new java.awt.Color(255, 255, 255));
        D.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        D.setForeground(new java.awt.Color(0, 0, 0));
        D.setText("D");
        D.addActionListener(this::DActionPerformed);
        jPanel1.add(D, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 66, -1));

        E.setBackground(new java.awt.Color(255, 255, 255));
        E.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        E.setForeground(new java.awt.Color(0, 0, 0));
        E.setText("E");
        E.addActionListener(this::EActionPerformed);
        jPanel1.add(E, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 66, -1));

        F.setBackground(new java.awt.Color(255, 255, 255));
        F.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        F.setForeground(new java.awt.Color(0, 0, 0));
        F.setText("F");
        F.addActionListener(this::FActionPerformed);
        jPanel1.add(F, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 20, 66, -1));

        G.setBackground(new java.awt.Color(255, 255, 255));
        G.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        G.setForeground(new java.awt.Color(0, 0, 0));
        G.setText("G");
        G.addActionListener(this::GActionPerformed);
        jPanel1.add(G, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 20, 66, -1));

        H.setBackground(new java.awt.Color(255, 255, 255));
        H.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        H.setForeground(new java.awt.Color(0, 0, 0));
        H.setText("H");
        H.addActionListener(this::HActionPerformed);
        jPanel1.add(H, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 66, -1));

        I.setBackground(new java.awt.Color(255, 255, 255));
        I.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        I.setForeground(new java.awt.Color(0, 0, 0));
        I.setText("I");
        I.addActionListener(this::IActionPerformed);
        jPanel1.add(I, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 20, 66, -1));

        J.setBackground(new java.awt.Color(255, 255, 255));
        J.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        J.setForeground(new java.awt.Color(0, 0, 0));
        J.setText("J");
        J.addActionListener(this::JActionPerformed);
        jPanel1.add(J, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 66, -1));

        K.setBackground(new java.awt.Color(255, 255, 255));
        K.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        K.setForeground(new java.awt.Color(0, 0, 0));
        K.setText("K");
        K.addActionListener(this::KActionPerformed);
        jPanel1.add(K, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, 66, -1));

        L.setBackground(new java.awt.Color(255, 255, 255));
        L.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        L.setForeground(new java.awt.Color(0, 0, 0));
        L.setText("L");
        L.addActionListener(this::LActionPerformed);
        jPanel1.add(L, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 60, 66, -1));

        M.setBackground(new java.awt.Color(255, 255, 255));
        M.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        M.setForeground(new java.awt.Color(0, 0, 0));
        M.setText("M");
        M.addActionListener(this::MActionPerformed);
        jPanel1.add(M, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 60, 66, -1));

        N.setBackground(new java.awt.Color(255, 255, 255));
        N.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        N.setForeground(new java.awt.Color(0, 0, 0));
        N.setText("N");
        N.addActionListener(this::NActionPerformed);
        jPanel1.add(N, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 60, 66, -1));

        O.setBackground(new java.awt.Color(255, 255, 255));
        O.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        O.setForeground(new java.awt.Color(0, 0, 0));
        O.setText("O");
        O.addActionListener(this::OActionPerformed);
        jPanel1.add(O, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 60, 66, -1));

        Ñ.setBackground(new java.awt.Color(255, 255, 255));
        Ñ.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Ñ.setForeground(new java.awt.Color(0, 0, 0));
        Ñ.setText("Ñ");
        Ñ.addActionListener(this::ÑActionPerformed);
        jPanel1.add(Ñ, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 60, 66, -1));

        P.setBackground(new java.awt.Color(255, 255, 255));
        P.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        P.setForeground(new java.awt.Color(0, 0, 0));
        P.setText("P");
        P.addActionListener(this::PActionPerformed);
        jPanel1.add(P, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 60, 66, -1));

        Q.setBackground(new java.awt.Color(255, 255, 255));
        Q.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Q.setForeground(new java.awt.Color(0, 0, 0));
        Q.setText("Q");
        Q.addActionListener(this::QActionPerformed);
        jPanel1.add(Q, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 60, 66, -1));

        R.setBackground(new java.awt.Color(255, 255, 255));
        R.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        R.setForeground(new java.awt.Color(0, 0, 0));
        R.setText("R");
        R.addActionListener(this::RActionPerformed);
        jPanel1.add(R, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 66, -1));

        S.setBackground(new java.awt.Color(255, 255, 255));
        S.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        S.setForeground(new java.awt.Color(0, 0, 0));
        S.setText("S");
        S.addActionListener(this::SActionPerformed);
        jPanel1.add(S, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 66, -1));

        T.setBackground(new java.awt.Color(255, 255, 255));
        T.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        T.setForeground(new java.awt.Color(0, 0, 0));
        T.setText("T");
        T.addActionListener(this::TActionPerformed);
        jPanel1.add(T, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 66, -1));

        U.setBackground(new java.awt.Color(255, 255, 255));
        U.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        U.setForeground(new java.awt.Color(0, 0, 0));
        U.setText("U");
        U.addActionListener(this::UActionPerformed);
        jPanel1.add(U, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 100, 66, -1));

        V.setBackground(new java.awt.Color(255, 255, 255));
        V.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        V.setForeground(new java.awt.Color(0, 0, 0));
        V.setText("V");
        V.addActionListener(this::VActionPerformed);
        jPanel1.add(V, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 100, 66, -1));

        W.setBackground(new java.awt.Color(255, 255, 255));
        W.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        W.setForeground(new java.awt.Color(0, 0, 0));
        W.setText("W");
        W.addActionListener(this::WActionPerformed);
        jPanel1.add(W, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 66, -1));

        X.setBackground(new java.awt.Color(255, 255, 255));
        X.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        X.setForeground(new java.awt.Color(0, 0, 0));
        X.setText("X");
        X.addActionListener(this::XActionPerformed);
        jPanel1.add(X, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 100, 66, -1));

        Y.setBackground(new java.awt.Color(255, 255, 255));
        Y.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Y.setForeground(new java.awt.Color(0, 0, 0));
        Y.setText("Y");
        Y.addActionListener(this::YActionPerformed);
        jPanel1.add(Y, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 100, 66, -1));

        Z.setBackground(new java.awt.Color(255, 255, 255));
        Z.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Z.setForeground(new java.awt.Color(0, 0, 0));
        Z.setText("Z");
        Z.addActionListener(this::ZActionPerformed);
        jPanel1.add(Z, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 100, 66, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Letras");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 0, -1, -1));

        B.setBackground(new java.awt.Color(255, 255, 255));
        B.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        B.setForeground(new java.awt.Color(0, 0, 0));
        B.setText("B");
        B.addActionListener(this::BActionPerformed);
        jPanel1.add(B, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 66, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 630, 140));

        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPistas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPistas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPistas.setToolTipText("");
        lblPistas.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jPanel5.add(lblPistas, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 23, 286, 139));

        lblCategoria.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCategoria.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCategoria.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel5.add(lblCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(7, 168, 286, 63));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("pistas");
        jPanel5.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(122, 1, 37, -1));

        lblMensajep.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMensajep.setForeground(new java.awt.Color(255, 0, 0));
        lblMensajep.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMensajep.setText(" ");
        lblMensajep.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        lblMensajep.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        lblMensajep.setInheritsPopupMenu(false);
        jPanel5.add(lblMensajep, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 280, 30));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 60, 300, 300));

        jPanel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel4.setText("PISTAS USADAS");

        lblPistausadas.setFont(new java.awt.Font("Dubai", 1, 18)); // NOI18N
        lblPistausadas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap(48, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(44, 44, 44))
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPistausadas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPistausadas, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        getContentPane().add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 130, 180, 60));

        btnReiniciar.setBackground(new java.awt.Color(255, 255, 255));
        btnReiniciar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(0, 0, 0));
        btnReiniciar.setText("Reiniciar Juego");
        btnReiniciar.addActionListener(this::btnReiniciarActionPerformed);
        getContentPane().add(btnReiniciar, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 500, 180, -1));

        lblDibujo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        getContentPane().add(lblDibujo, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 300, 300));

        lblguiones.setEditable(false);
        lblguiones.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblguiones.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        lblguiones.setAutoscrolls(false);
        lblguiones.addActionListener(this::lblguionesActionPerformed);
        getContentPane().add(lblguiones, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 390, 400, 51));

        btnCategoria.setBackground(new java.awt.Color(255, 255, 255));
        btnCategoria.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCategoria.setForeground(new java.awt.Color(0, 0, 0));
        btnCategoria.setText("Pista categoria");
        btnCategoria.addActionListener(this::btnCategoriaActionPerformed);

        btnPista.setBackground(new java.awt.Color(255, 255, 255));
        btnPista.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPista.setForeground(new java.awt.Color(0, 0, 0));
        btnPista.setText("Pista escrita");
        btnPista.addActionListener(this::btnPistaActionPerformed);

        btnRevelar.setBackground(new java.awt.Color(255, 255, 255));
        btnRevelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRevelar.setForeground(new java.awt.Color(0, 0, 0));
        btnRevelar.setText("Revelar letra");
        btnRevelar.addActionListener(this::btnRevelarActionPerformed);

        PISTAS.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PISTAS.setText("Pistas");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRevelar, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPista, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 19, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(PISTAS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(PISTAS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPista, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRevelar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(13, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 340, -1, 140));

        btnSalir.setBackground(new java.awt.Color(255, 255, 255));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(0, 0, 0));
        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);
        getContentPane().add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 540, 180, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Controles de juego");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 480, -1, -1));

        lblContador.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblContador.setForeground(new java.awt.Color(0, 0, 0));
        lblContador.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 370, 220, 20));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AActionPerformed
        jugarLetra('a',A);
        
    }//GEN-LAST:event_AActionPerformed

    private void CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CActionPerformed
        jugarLetra('c',C);
       
    }//GEN-LAST:event_CActionPerformed

    private void DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DActionPerformed
        jugarLetra('d',D);
        
    }//GEN-LAST:event_DActionPerformed

    private void EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EActionPerformed
        jugarLetra('e',E);
        
    }//GEN-LAST:event_EActionPerformed

    private void FActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FActionPerformed
        jugarLetra('f',F);
        
    }//GEN-LAST:event_FActionPerformed

    private void GActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GActionPerformed
        jugarLetra('g',G);
      
    }//GEN-LAST:event_GActionPerformed

    private void HActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HActionPerformed
        jugarLetra('h',H);
       
    }//GEN-LAST:event_HActionPerformed

    private void IActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IActionPerformed
        jugarLetra('i',I);
       
    }//GEN-LAST:event_IActionPerformed

    private void JActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JActionPerformed
        jugarLetra('j',J);
       
    }//GEN-LAST:event_JActionPerformed

    private void KActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KActionPerformed
        jugarLetra('k',K);
      
    }//GEN-LAST:event_KActionPerformed

    private void LActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LActionPerformed
        jugarLetra('l',L);
        
    }//GEN-LAST:event_LActionPerformed

    private void MActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MActionPerformed
        jugarLetra('m',M);
      
    }//GEN-LAST:event_MActionPerformed

    private void NActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NActionPerformed
        jugarLetra('n',N);
      
    }//GEN-LAST:event_NActionPerformed

    private void OActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OActionPerformed
        jugarLetra('o',O);
      
    }//GEN-LAST:event_OActionPerformed

    private void ÑActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ÑActionPerformed
        jugarLetra('ñ',Ñ);
   
    }//GEN-LAST:event_ÑActionPerformed

    private void PActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PActionPerformed
        jugarLetra('p',P);
      
    }//GEN-LAST:event_PActionPerformed

    private void QActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QActionPerformed
        jugarLetra('q',Q);
       
    }//GEN-LAST:event_QActionPerformed

    private void RActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RActionPerformed
        jugarLetra('r',R);
 
    }//GEN-LAST:event_RActionPerformed

    private void SActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SActionPerformed
        jugarLetra('s',S);
    
    }//GEN-LAST:event_SActionPerformed

    private void TActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TActionPerformed
        jugarLetra('t',T);
   
    }//GEN-LAST:event_TActionPerformed

    private void UActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UActionPerformed
        jugarLetra('u',U);
     
    }//GEN-LAST:event_UActionPerformed

    private void VActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VActionPerformed
        jugarLetra('v',V);
     
    }//GEN-LAST:event_VActionPerformed

    private void WActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WActionPerformed
        jugarLetra('w',W);

    }//GEN-LAST:event_WActionPerformed

    private void XActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_XActionPerformed
        jugarLetra('x',X);

    }//GEN-LAST:event_XActionPerformed

    private void YActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_YActionPerformed
        jugarLetra('y',Y);

    }//GEN-LAST:event_YActionPerformed

    private void ZActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ZActionPerformed
        jugarLetra('z',Z);

    }//GEN-LAST:event_ZActionPerformed

    private void lblguionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblguionesActionPerformed
        
    }//GEN-LAST:event_lblguionesActionPerformed

    private void BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BActionPerformed
        jugarLetra('b',B);

    }//GEN-LAST:event_BActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        juego.reiniciarJuego();
        
        numeroPalabra = 1;
        
        juego.reiniciarPistas();
        
        lblContador.setText("Palabra: " + numeroPalabra + "/200");

        lblguiones.setText(juego.mostrarPalabra());

        lblPuntos.setText("" + juego.getPuntos());

        lblVidas.setText(juego.getVidas() + "/7");

        lblPistausadas.setText(juego.getPistasUsadas() + "/3");

        lblMensajep.setText("");
        lblCategoria.setText("");
        lblPistas.setText("");

        // Reactivar botones
        A.setEnabled(true);
        B.setEnabled(true);
        C.setEnabled(true);
        D.setEnabled(true);
        E.setEnabled(true);
        F.setEnabled(true);
        G.setEnabled(true);
        H.setEnabled(true);
        I.setEnabled(true);
        J.setEnabled(true);
        K.setEnabled(true);
        L.setEnabled(true);
        M.setEnabled(true);
        N.setEnabled(true);
        Ñ.setEnabled(true);
        O.setEnabled(true);
        P.setEnabled(true);
        Q.setEnabled(true);
        R.setEnabled(true);
        S.setEnabled(true);
        T.setEnabled(true);
        U.setEnabled(true);
        V.setEnabled(true);
        W.setEnabled(true);
        X.setEnabled(true);
        Y.setEnabled(true);
        Z.setEnabled(true);
        
        cabeza.setVisible(false);
        torso.setVisible(false);
        brazoD.setVisible(false);
        brazoI.setVisible(false);
        piernaD.setVisible(false);
        piernaI.setVisible(false);
        cuerda.setVisible(false);
        actualizarImagen();
    }//GEN-LAST:event_btnReiniciarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        //cerrar la aplicación
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnPistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPistaActionPerformed

        if(juego.puedeUsarPista()) {

            juego.usarPista();
            juego.restarPuntos(20);

            lblPistas.setText("<html><body style='width:200px'>" + juego.getpistaEscrita() + "</body></html>");

            lblPistausadas.setText(juego.getPistasUsadas() + "/3");
            lblPuntos.setText(String.valueOf(juego.getPuntos()));

        } else {

            lblMensajep.setText("Lo siento, No tienes más pistas");
        }
    }//GEN-LAST:event_btnPistaActionPerformed

    private void btnRevelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRevelarActionPerformed

        if(juego.puedeUsarPista()) {

            juego.usarPista();
            juego.restarPuntos(50);

            juego.getrevelarLetra();

            lblguiones.setText(juego.mostrarPalabra());

            lblPistausadas.setText(juego.getPistasUsadas() + "/3");
            lblPuntos.setText(String.valueOf(juego.getPuntos()));

        } else {

            lblMensajep.setText("Lo siento, No tienes más pistas");
            lblMensajep.setForeground(java.awt.Color.RED);
        }
    }//GEN-LAST:event_btnRevelarActionPerformed

    private void btnCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriaActionPerformed

        if(juego.puedeUsarPista()) {

            juego.usarPista();
            juego.restarPuntos(30);

            lblCategoria.setText("<html><body style='width:200px'>" + juego.getpistaCategoria() + "</body></html>");

            lblPistausadas.setText(juego.getPistasUsadas() + "/3");
            lblPuntos.setText(String.valueOf(juego.getPuntos()));

        } else {

            lblMensajep.setText("Lo siento, No tienes más pistas");
            lblMensajep.setForeground(java.awt.Color.RED);
        }
    }//GEN-LAST:event_btnCategoriaActionPerformed

    /**
     * @param args the command line arguments
     */
 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton A;
    private javax.swing.JButton B;
    private javax.swing.JButton C;
    private javax.swing.JButton D;
    private javax.swing.JButton E;
    private javax.swing.JButton F;
    private javax.swing.JButton G;
    private javax.swing.JButton H;
    private javax.swing.JButton I;
    private javax.swing.JButton J;
    private javax.swing.JButton K;
    private javax.swing.JButton L;
    private javax.swing.JButton M;
    private javax.swing.JButton N;
    private javax.swing.JButton O;
    private javax.swing.JButton P;
    private javax.swing.JLabel PISTAS;
    private javax.swing.JButton Q;
    private javax.swing.JButton R;
    private javax.swing.JButton S;
    private javax.swing.JButton T;
    private javax.swing.JButton U;
    private javax.swing.JButton V;
    private javax.swing.JButton W;
    private javax.swing.JButton X;
    private javax.swing.JButton Y;
    private javax.swing.JButton Z;
    private javax.swing.JButton btnCategoria;
    private javax.swing.JButton btnPista;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnRevelar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jpJugador;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblDibujo;
    private javax.swing.JLabel lblMensajep;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPistas;
    private javax.swing.JLabel lblPistausadas;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblVidas;
    private javax.swing.JTextField lblguiones;
    private javax.swing.JButton Ñ;
    // End of variables declaration//GEN-END:variables
}
