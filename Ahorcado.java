package proyectofinal;

import java.util.ArrayList;
import java.util.Random;

/**
 * Clase principal que representa el juego del Ahorcado.
 * Gestiona la lógica del juego, controlando las palabras, el jugador, los puntos y las pistas.
 */

public class Ahorcado {
    //--ATRIBUTOS--
    private Jugador jugador1;
    private int puntos;
    private int pistasUsadas = 0;
    private int maxPistas = 3;
    private Palabra palabraOculta;
    private ArrayList<Palabra> listaPalabras;
    private boolean jugando =true;
    private char[] palabraGuiones;
    private int palabrasCompletadas = 0;

    //--CONSTRUCTOR--
      /**
     * Constructor del juego del Ahorcado.
     * Inicializa al jugador, carga la lista de palabras, selecciona una palabra aleatoria,
     * genera la representación en guiones de la palabra y obtiene las pistas iniciales.
     * @param nombre Nombre del jugador que participarán en el juego.
     */

    public Ahorcado(String nombre) {
        this.jugador1 = new Jugador(nombre);
        this.puntos = 0;
        this.listaPalabras = new ArrayList<>();
        this.llenarListaPalabras();
        this.palabraRandom();
        guiones();
        this.getpistaCategoria();
        this.getpistaEscrita();
          
    }
    
    /**
     * Método para cargar las palabras predefinidas en la lista.
     * Se encarga de adicionar palabras asociadas a distintas categorías (Animales, Países, Objetos, Comidas).
     */
    
    private void llenarListaPalabras(){
    //   Agregamos las palabras a la lista 
        // ==========================
        // CATEGORIAS
        // ==========================
        
        this.listaPalabras.add(new Palabra("perro", Categorias.ANIMALES, "Animal doméstico conocido por ser leal, protector y considerado el mejor amigo del ser humano."));
        this.listaPalabras.add(new Palabra("gato", Categorias.ANIMALES, "Felino pequeño e independiente que suele maullar y dormir muchas horas al día."));
        this.listaPalabras.add(new Palabra("elefante", Categorias.ANIMALES, "Es el mamífero terrestre más grande del mundo y posee una trompa muy larga."));
        this.listaPalabras.add(new Palabra("jirafa", Categorias.ANIMALES, "Animal africano famoso por tener el cuello extremadamente largo."));
        this.listaPalabras.add(new Palabra("tigre", Categorias.ANIMALES, "Felino salvaje de gran tamaño reconocido por sus rayas negras."));
        this.listaPalabras.add(new Palabra("leon", Categorias.ANIMALES, "Felino conocido popularmente como el rey de la selva."));
        this.listaPalabras.add(new Palabra("conejo", Categorias.ANIMALES, "Pequeño animal de largas orejas al que le encantan las zanahorias."));
        this.listaPalabras.add(new Palabra("canguro", Categorias.ANIMALES, "Mamífero australiano que se desplaza dando saltos y lleva a sus crías en una bolsa."));
        this.listaPalabras.add(new Palabra("hipopotamo", Categorias.ANIMALES, "Animal enorme que vive cerca de ríos y pasa mucho tiempo dentro del agua."));
        this.listaPalabras.add(new Palabra("rinoceronte", Categorias.ANIMALES, "Mamífero pesado reconocido por el gran cuerno que tiene en su nariz."));
        this.listaPalabras.add(new Palabra("zorro", Categorias.ANIMALES, "Animal salvaje famoso por ser muy inteligente y astuto."));
        this.listaPalabras.add(new Palabra("lobo", Categorias.ANIMALES, "Animal parecido a un perro salvaje que suele vivir en manadas."));
        this.listaPalabras.add(new Palabra("delfin", Categorias.ANIMALES, "Mamífero marino muy inteligente que suele vivir en grupos."));
        this.listaPalabras.add(new Palabra("ballena", Categorias.ANIMALES, "Gigantesco animal marino considerado uno de los más grandes del planeta."));
        this.listaPalabras.add(new Palabra("pinguino", Categorias.ANIMALES, "Ave que no puede volar y habita principalmente en zonas frías."));
        this.listaPalabras.add(new Palabra("aguila", Categorias.ANIMALES, "Ave rapaz reconocida por su gran visión y capacidad para cazar."));
        this.listaPalabras.add(new Palabra("serpiente", Categorias.ANIMALES, "Reptil alargado que se desplaza arrastrándose y no tiene patas."));
        this.listaPalabras.add(new Palabra("cocodrilo", Categorias.ANIMALES, "Reptil acuático con mandíbulas muy fuertes y dientes afilados."));
        this.listaPalabras.add(new Palabra("murcielago", Categorias.ANIMALES, "Único mamífero capaz de volar naturalmente."));
        this.listaPalabras.add(new Palabra("ardilla", Categorias.ANIMALES, "Pequeño roedor que suele guardar nueces y trepar árboles."));
        this.listaPalabras.add(new Palabra("caballo", Categorias.ANIMALES, "Animal utilizado desde hace siglos para montar y transportar personas."));
        this.listaPalabras.add(new Palabra("oveja", Categorias.ANIMALES, "Animal de granja conocido por producir lana."));
        this.listaPalabras.add(new Palabra("vaca", Categorias.ANIMALES, "Animal doméstico criado principalmente para producir leche."));
        this.listaPalabras.add(new Palabra("mono", Categorias.ANIMALES, "Primate muy ágil al que normalmente se le relaciona con los plátanos."));
        this.listaPalabras.add(new Palabra("camello", Categorias.ANIMALES, "Animal del desierto famoso por sus jorobas."));
        this.listaPalabras.add(new Palabra("oso", Categorias.ANIMALES, "Mamífero grande y fuerte al que le gusta mucho la miel."));
        this.listaPalabras.add(new Palabra("koala", Categorias.ANIMALES, "Animal australiano que vive en árboles y come eucalipto."));
        this.listaPalabras.add(new Palabra("hamster", Categorias.ANIMALES, "Pequeño roedor doméstico muy popular como mascota."));
        this.listaPalabras.add(new Palabra("pulpo", Categorias.ANIMALES, "Animal marino con ocho tentáculos y gran inteligencia."));
        this.listaPalabras.add(new Palabra("tortuga", Categorias.ANIMALES, "Reptil protegido por un caparazón muy resistente."));
        this.listaPalabras.add(new Palabra("gallina", Categorias.ANIMALES, "Ave doméstica criada principalmente para poner huevos."));
        this.listaPalabras.add(new Palabra("pato", Categorias.ANIMALES, "Ave acuática conocida por nadar y hacer sonidos como cuac."));
        this.listaPalabras.add(new Palabra("iguana", Categorias.ANIMALES, "Reptil de sangre fría muy común en climas tropicales."));
        this.listaPalabras.add(new Palabra("cebra", Categorias.ANIMALES, "Animal africano parecido a un caballo con rayas blancas y negras."));
        this.listaPalabras.add(new Palabra("mapache", Categorias.ANIMALES, "Mamífero nocturno reconocido por las manchas oscuras alrededor de sus ojos."));
        this.listaPalabras.add(new Palabra("flamenco", Categorias.ANIMALES, "Ave de color rosado que suele mantenerse sobre una sola pata."));
        this.listaPalabras.add(new Palabra("alce", Categorias.ANIMALES, "Animal de gran tamaño famoso por sus enormes cuernos."));
        this.listaPalabras.add(new Palabra("foca", Categorias.ANIMALES, "Mamífero marino que habita regiones muy frías."));
        this.listaPalabras.add(new Palabra("ciervo", Categorias.ANIMALES, "Animal herbívoro conocido por sus astas."));
        this.listaPalabras.add(new Palabra("pantera", Categorias.ANIMALES, "Felino oscuro reconocido por ser sigiloso y rápido."));

        // ==========================
        // PAISES
        // ==========================

        this.listaPalabras.add(new Palabra("colombia", Categorias.PAISES, "País sudamericano famoso por su café, biodiversidad y música."));
        this.listaPalabras.add(new Palabra("mexico", Categorias.PAISES, "País reconocido mundialmente por los tacos y la cultura mariachi."));
        this.listaPalabras.add(new Palabra("argentina", Categorias.PAISES, "País conocido por el tango, el mate y el fútbol."));
        this.listaPalabras.add(new Palabra("brasil", Categorias.PAISES, "País sudamericano famoso por el carnaval y la samba."));
        this.listaPalabras.add(new Palabra("canada", Categorias.PAISES, "País norteamericano cuya bandera tiene una hoja de arce."));
        this.listaPalabras.add(new Palabra("francia", Categorias.PAISES, "País europeo donde se encuentra la famosa Torre Eiffel."));
        this.listaPalabras.add(new Palabra("alemania", Categorias.PAISES, "País reconocido por su tecnología y marcas de automóviles."));
        this.listaPalabras.add(new Palabra("japon", Categorias.PAISES, "País asiático famoso por el anime y la tecnología."));
        this.listaPalabras.add(new Palabra("china", Categorias.PAISES, "País donde se encuentra la Gran Muralla China."));
        this.listaPalabras.add(new Palabra("india", Categorias.PAISES, "País asiático famoso por el Taj Mahal y su cultura."));
        this.listaPalabras.add(new Palabra("italia", Categorias.PAISES, "País europeo conocido por la pizza y la pasta."));
        this.listaPalabras.add(new Palabra("españa", Categorias.PAISES, "País europeo reconocido por hablar español."));
        this.listaPalabras.add(new Palabra("portugal", Categorias.PAISES, "País europeo donde nació Cristiano Ronaldo."));
        this.listaPalabras.add(new Palabra("noruega", Categorias.PAISES, "País nórdico famoso por sus fiordos."));
        this.listaPalabras.add(new Palabra("suecia", Categorias.PAISES, "País europeo reconocido por su alta calidad de vida."));
        this.listaPalabras.add(new Palabra("rusia", Categorias.PAISES, "Es el país más grande del planeta."));
        this.listaPalabras.add(new Palabra("ucrania", Categorias.PAISES, "País europeo ubicado al este del continente."));
        this.listaPalabras.add(new Palabra("egipto", Categorias.PAISES, "País africano famoso por las pirámides."));
        this.listaPalabras.add(new Palabra("chile", Categorias.PAISES, "País sudamericano conocido por su territorio largo y angosto."));
        this.listaPalabras.add(new Palabra("peru", Categorias.PAISES, "País donde se encuentra Machu Picchu."));
        this.listaPalabras.add(new Palabra("ecuador", Categorias.PAISES, "País atravesado por la línea ecuatorial."));
        this.listaPalabras.add(new Palabra("venezuela", Categorias.PAISES, "País donde se encuentra el Salto Ángel."));
        this.listaPalabras.add(new Palabra("panama", Categorias.PAISES, "País famoso por su importante canal marítimo."));
        this.listaPalabras.add(new Palabra("uruguay", Categorias.PAISES, "Pequeño país sudamericano reconocido por sus playas."));
        this.listaPalabras.add(new Palabra("paraguay", Categorias.PAISES, "País sudamericano sin salida directa al mar."));
        this.listaPalabras.add(new Palabra("bolivia", Categorias.PAISES, "País famoso por el Salar de Uyuni."));
        this.listaPalabras.add(new Palabra("corea", Categorias.PAISES, "País asiático relacionado con el K-pop."));
        this.listaPalabras.add(new Palabra("tailandia", Categorias.PAISES, "País asiático muy visitado por turistas."));
        this.listaPalabras.add(new Palabra("grecia", Categorias.PAISES, "Lugar considerado la cuna de la filosofía."));
        this.listaPalabras.add(new Palabra("turquia", Categorias.PAISES, "País ubicado entre Europa y Asia."));
        this.listaPalabras.add(new Palabra("suiza", Categorias.PAISES, "País famoso por sus relojes y chocolates."));
        this.listaPalabras.add(new Palabra("belgica", Categorias.PAISES, "País europeo reconocido por sus waffles."));
        this.listaPalabras.add(new Palabra("polonia", Categorias.PAISES, "País ubicado en Europa central."));
        this.listaPalabras.add(new Palabra("australia", Categorias.PAISES, "País y continente famoso por sus canguros."));
        this.listaPalabras.add(new Palabra("nigeria", Categorias.PAISES, "Uno de los países más poblados de África."));
        this.listaPalabras.add(new Palabra("marruecos", Categorias.PAISES, "País africano ubicado cerca de España."));
        this.listaPalabras.add(new Palabra("cuba", Categorias.PAISES, "Isla caribeña famosa por su música y cultura."));
        this.listaPalabras.add(new Palabra("haiti", Categorias.PAISES, "País que comparte isla con República Dominicana."));
        this.listaPalabras.add(new Palabra("islandia", Categorias.PAISES, "País conocido por volcanes y hielo."));
        this.listaPalabras.add(new Palabra("finlandia", Categorias.PAISES, "País europeo famoso por sus inviernos extremadamente fríos."));
        
        // ==========================
        // OBJETOS
        // ==========================

        this.listaPalabras.add(new Palabra("martillo", Categorias.OBJETOS, "Herramienta utilizada para clavar o golpear objetos con fuerza."));
        this.listaPalabras.add(new Palabra("destornillador", Categorias.OBJETOS, "Herramienta diseñada para ajustar o quitar tornillos."));
        this.listaPalabras.add(new Palabra("computador", Categorias.OBJETOS, "Dispositivo electrónico utilizado para procesar información y realizar tareas."));
        this.listaPalabras.add(new Palabra("teclado", Categorias.OBJETOS, "Objeto con teclas que sirve para escribir en un computador."));
        this.listaPalabras.add(new Palabra("mouse", Categorias.OBJETOS, "Dispositivo que controla el cursor en la pantalla."));
        this.listaPalabras.add(new Palabra("celular", Categorias.OBJETOS, "Dispositivo portátil usado para llamar, chatear y navegar en internet."));
        this.listaPalabras.add(new Palabra("televisor", Categorias.OBJETOS, "Aparato electrónico utilizado para ver programas y películas."));
        this.listaPalabras.add(new Palabra("silla", Categorias.OBJETOS, "Mueble diseñado para que una persona pueda sentarse."));
        this.listaPalabras.add(new Palabra("mesa", Categorias.OBJETOS, "Mueble utilizado para apoyar objetos o comer."));
        this.listaPalabras.add(new Palabra("cuaderno", Categorias.OBJETOS, "Objeto formado por hojas que sirve para escribir notas."));
        this.listaPalabras.add(new Palabra("lapiz", Categorias.OBJETOS, "Instrumento utilizado para escribir o dibujar."));
        this.listaPalabras.add(new Palabra("borrador", Categorias.OBJETOS, "Objeto utilizado para eliminar trazos de lápiz."));
        this.listaPalabras.add(new Palabra("mochila", Categorias.OBJETOS, "Bolso que se lleva en la espalda para cargar objetos."));
        this.listaPalabras.add(new Palabra("reloj", Categorias.OBJETOS, "Objeto utilizado para conocer la hora."));
        this.listaPalabras.add(new Palabra("ventilador", Categorias.OBJETOS, "Aparato que produce aire para refrescar espacios."));
        this.listaPalabras.add(new Palabra("licuadora", Categorias.OBJETOS, "Electrodoméstico utilizado para triturar o mezclar alimentos."));
        this.listaPalabras.add(new Palabra("nevera", Categorias.OBJETOS, "Electrodoméstico que mantiene fríos los alimentos."));
        this.listaPalabras.add(new Palabra("microondas", Categorias.OBJETOS, "Aparato utilizado para calentar comida rápidamente."));
        this.listaPalabras.add(new Palabra("cargador", Categorias.OBJETOS, "Accesorio utilizado para dar energía a dispositivos electrónicos."));
        this.listaPalabras.add(new Palabra("camara", Categorias.OBJETOS, "Dispositivo utilizado para tomar fotografías o grabar videos."));
        this.listaPalabras.add(new Palabra("parlante", Categorias.OBJETOS, "Objeto que reproduce sonido o música."));
        this.listaPalabras.add(new Palabra("impresora", Categorias.OBJETOS, "Máquina utilizada para imprimir documentos o imágenes."));
        this.listaPalabras.add(new Palabra("monitor", Categorias.OBJETOS, "Pantalla donde se visualiza la información del computador."));
        this.listaPalabras.add(new Palabra("audifonos", Categorias.OBJETOS, "Accesorio utilizado para escuchar sonido de manera privada."));
        this.listaPalabras.add(new Palabra("linterna", Categorias.OBJETOS, "Objeto portátil utilizado para iluminar lugares oscuros."));
        this.listaPalabras.add(new Palabra("sombrilla", Categorias.OBJETOS, "Objeto utilizado para protegerse de la lluvia."));
        this.listaPalabras.add(new Palabra("maleta", Categorias.OBJETOS, "Objeto utilizado para guardar ropa y viajar."));
        this.listaPalabras.add(new Palabra("espejo", Categorias.OBJETOS, "Superficie que refleja la imagen de las personas."));
        this.listaPalabras.add(new Palabra("cuchillo", Categorias.OBJETOS, "Utensilio con filo utilizado para cortar alimentos."));
        this.listaPalabras.add(new Palabra("tenedor", Categorias.OBJETOS, "Utensilio de cocina usado para pinchar comida."));
        this.listaPalabras.add(new Palabra("cuchara", Categorias.OBJETOS, "Utensilio utilizado para comer líquidos como sopa."));
        this.listaPalabras.add(new Palabra("botella", Categorias.OBJETOS, "Recipiente utilizado para almacenar líquidos."));
        this.listaPalabras.add(new Palabra("candado", Categorias.OBJETOS, "Objeto metálico utilizado para asegurar puertas o cajas."));
        this.listaPalabras.add(new Palabra("radio", Categorias.OBJETOS, "Dispositivo utilizado para escuchar emisoras."));
        this.listaPalabras.add(new Palabra("calculadora", Categorias.OBJETOS, "Herramienta electrónica usada para realizar operaciones matemáticas."));
        this.listaPalabras.add(new Palabra("cepillo", Categorias.OBJETOS, "Objeto utilizado para peinar o limpiar."));
        this.listaPalabras.add(new Palabra("almohada", Categorias.OBJETOS, "Objeto suave utilizado para apoyar la cabeza al dormir."));
        this.listaPalabras.add(new Palabra("sabana", Categorias.OBJETOS, "Tela utilizada para cubrir la cama."));
        this.listaPalabras.add(new Palabra("taladro", Categorias.OBJETOS, "Herramienta eléctrica utilizada para hacer agujeros."));
        this.listaPalabras.add(new Palabra("bicicleta", Categorias.OBJETOS, "Vehículo de dos ruedas impulsado por pedales."));

        // ==========================
        // COMIDAS
        // ==========================

        this.listaPalabras.add(new Palabra("pizza", Categorias.COMIDAS, "Comida italiana preparada con masa, queso y salsa."));
        this.listaPalabras.add(new Palabra("hamburguesa", Categorias.COMIDAS, "Comida rápida hecha con pan, carne y vegetales."));
        this.listaPalabras.add(new Palabra("lasaña", Categorias.COMIDAS, "Plato de pasta preparado en capas con carne y queso."));
        this.listaPalabras.add(new Palabra("empanada", Categorias.COMIDAS, "Masa rellena que puede ser frita u horneada."));
        this.listaPalabras.add(new Palabra("arepa", Categorias.COMIDAS, "Comida tradicional hecha de maíz muy popular en Colombia."));
        this.listaPalabras.add(new Palabra("sushi", Categorias.COMIDAS, "Comida japonesa preparada con arroz y pescado."));
        this.listaPalabras.add(new Palabra("tacos", Categorias.COMIDAS, "Comida mexicana servida dentro de tortillas."));
        this.listaPalabras.add(new Palabra("burrito", Categorias.COMIDAS, "Tortilla enrollada rellena de carne, arroz y otros ingredientes."));
        this.listaPalabras.add(new Palabra("ensalada", Categorias.COMIDAS, "Plato preparado principalmente con vegetales."));
        this.listaPalabras.add(new Palabra("sandwich", Categorias.COMIDAS, "Comida hecha con pan y diferentes rellenos."));
        this.listaPalabras.add(new Palabra("hotdog", Categorias.COMIDAS, "Pan largo acompañado de una salchicha."));
        this.listaPalabras.add(new Palabra("spaghetti", Categorias.COMIDAS, "Pasta larga muy popular en la comida italiana."));
        this.listaPalabras.add(new Palabra("arroz", Categorias.COMIDAS, "Alimento básico que acompaña muchas comidas."));
        this.listaPalabras.add(new Palabra("frijoles", Categorias.COMIDAS, "Legumbre muy utilizada en platos tradicionales."));
        this.listaPalabras.add(new Palabra("pollo", Categorias.COMIDAS, "Carne blanca proveniente de un ave."));
        this.listaPalabras.add(new Palabra("carne", Categorias.COMIDAS, "Alimento rico en proteínas de origen animal."));
        this.listaPalabras.add(new Palabra("pescado", Categorias.COMIDAS, "Alimento proveniente del mar o ríos."));
        this.listaPalabras.add(new Palabra("helado", Categorias.COMIDAS, "Postre frío disponible en muchos sabores."));
        this.listaPalabras.add(new Palabra("pastel", Categorias.COMIDAS, "Postre dulce muy usado en celebraciones."));
        this.listaPalabras.add(new Palabra("galletas", Categorias.COMIDAS, "Dulces crujientes que suelen acompañar bebidas."));
        this.listaPalabras.add(new Palabra("brownie", Categorias.COMIDAS, "Postre de chocolate con textura suave."));
        this.listaPalabras.add(new Palabra("chocolate", Categorias.COMIDAS, "Dulce elaborado a partir del cacao."));
        this.listaPalabras.add(new Palabra("cereal", Categorias.COMIDAS, "Alimento comúnmente consumido en el desayuno."));
        this.listaPalabras.add(new Palabra("yogurt", Categorias.COMIDAS, "Producto lácteo cremoso y ligeramente ácido."));
        this.listaPalabras.add(new Palabra("panqueque", Categorias.COMIDAS, "Masa dulce y delgada que suele comerse con miel."));
        this.listaPalabras.add(new Palabra("croissant", Categorias.COMIDAS, "Pan francés famoso por su forma de media luna."));
        this.listaPalabras.add(new Palabra("salchipapa", Categorias.COMIDAS, "Comida rápida preparada con papas fritas y salchicha."));
        this.listaPalabras.add(new Palabra("tamal", Categorias.COMIDAS, "Preparación envuelta en hojas y cocinada al vapor."));
        this.listaPalabras.add(new Palabra("ceviche", Categorias.COMIDAS, "Plato preparado con pescado y jugo de limón."));
        this.listaPalabras.add(new Palabra("paella", Categorias.COMIDAS, "Comida típica española preparada con arroz."));
        this.listaPalabras.add(new Palabra("ramen", Categorias.COMIDAS, "Sopa japonesa servida con fideos."));
        this.listaPalabras.add(new Palabra("donas", Categorias.COMIDAS, "Dulce circular con un agujero en el centro."));
        this.listaPalabras.add(new Palabra("cupcake", Categorias.COMIDAS, "Pequeño pastel decorado individualmente."));
        this.listaPalabras.add(new Palabra("omelette", Categorias.COMIDAS, "Preparación hecha principalmente con huevo."));
        this.listaPalabras.add(new Palabra("quesadilla", Categorias.COMIDAS, "Tortilla rellena de queso y otros ingredientes."));
        this.listaPalabras.add(new Palabra("nachos", Categorias.COMIDAS, "Totopos acompañados normalmente con queso."));
        this.listaPalabras.add(new Palabra("albondigas", Categorias.COMIDAS,"Bolas de carne condimentada que suelen servirse con salsa."));
        this.listaPalabras.add(new Palabra("papas", Categorias.COMIDAS, "Tubérculo utilizado en muchísimas recetas."));
        this.listaPalabras.add(new Palabra("gelatina", Categorias.COMIDAS, "Postre suave y tembloroso de diferentes sabores."));
        this.listaPalabras.add(new Palabra("flan", Categorias.COMIDAS, "Postre dulce cubierto con caramelo."));
        
        // ==========================
        // DEPORTES
        // ==========================
        
        this.listaPalabras.add(new Palabra("futbol", Categorias.DEPORTES, "Deporte más popular del mundo que se juega con un balón y dos equipos."));
        this.listaPalabras.add(new Palabra("baloncesto", Categorias.DEPORTES, "Deporte donde se marcan canastas lanzando un balón a un aro."));
        this.listaPalabras.add(new Palabra("beisbol", Categorias.DEPORTES, "Deporte americano que se juega con bate y pelota."));
        this.listaPalabras.add(new Palabra("tenis", Categorias.DEPORTES, "Deporte que se juega con raquetas y una pelota."));
        this.listaPalabras.add(new Palabra("natacion", Categorias.DEPORTES, "Deporte acuático donde los competidores nadan en una piscina."));
        this.listaPalabras.add(new Palabra("boxeo", Categorias.DEPORTES, "Deporte de combate donde dos personas libran con los puños."));
        this.listaPalabras.add(new Palabra("atletismo", Categorias.DEPORTES, "Conjunto de disciplinas que incluyen carreras y saltos."));
        this.listaPalabras.add(new Palabra("voleibol", Categorias.DEPORTES, "Deporte donde se golpea un balón por encima de una red."));
        this.listaPalabras.add(new Palabra("golf", Categorias.DEPORTES, "Deporte que se practica golpeando una pelota con palos."));
        this.listaPalabras.add(new Palabra("ciclismo", Categorias.DEPORTES, "Deporte que se practica montado en bicicleta."));
        this.listaPalabras.add(new Palabra("lucha", Categorias.DEPORTES, "Deporte de combate cuerpo a cuerpo."));
        this.listaPalabras.add(new Palabra("ajedrez", Categorias.DEPORTES, "Juego de mesa considerado deporte mental."));
        this.listaPalabras.add(new Palabra("rugby", Categorias.DEPORTES, "Deporte de equipo muy popular en Inglaterra."));
        this.listaPalabras.add(new Palabra("badminton", Categorias.DEPORTES, "Deporte de raqueta donde se golpea un volante."));
        this.listaPalabras.add(new Palabra("balonmano", Categorias.DEPORTES, "Deporte que se juega lanzando una pelota con las manos."));
        this.listaPalabras.add(new Palabra("surf", Categorias.DEPORTES, "Deporte acuático que se practica sobre una tabla."));
        this.listaPalabras.add(new Palabra("esqui", Categorias.DEPORTES, "Deporte de invierno que se practica en la nieve."));
        this.listaPalabras.add(new Palabra("snowboard", Categorias.DEPORTES, "Deporte de invierno sobre una tabla en la nieve."));
        this.listaPalabras.add(new Palabra("karate", Categorias.DEPORTES, "Arte marcial japonés de origen okinawense."));
        this.listaPalabras.add(new Palabra("taekwondo", Categorias.DEPORTES, "Arte marcial coreano conocido por sus patadas."));
        this.listaPalabras.add(new Palabra("judo", Categorias.DEPORTES, "Arte marcial japonés basado en proyecciones."));
        this.listaPalabras.add(new Palabra("pesca", Categorias.DEPORTES, "Actividad que consiste en atrapar peces."));
        this.listaPalabras.add(new Palabra("maraton", Categorias.DEPORTES, "Carrera de larga distancia de 42 kilómetros."));
        this.listaPalabras.add(new Palabra("equitacion", Categorias.DEPORTES, "Deporte que se practica montando a caballo."));
        this.listaPalabras.add(new Palabra("patinaje", Categorias.DEPORTES, "Deporte que se practica sobre patines."));
        this.listaPalabras.add(new Palabra("gimnasia", Categorias.DEPORTES, "Deporte de ejercicios físicos y acrobáticos."));
        this.listaPalabras.add(new Palabra("vela", Categorias.DEPORTES, "Deporte náutico que se practica con embarcaciones de vela."));
        this.listaPalabras.add(new Palabra("remo", Categorias.DEPORTES, "Deporte náutico que se practica remando."));
        this.listaPalabras.add(new Palabra("escalada", Categorias.DEPORTES, "Deporte que consiste en escalar paredes o montañas."));
        this.listaPalabras.add(new Palabra("tiro", Categorias.DEPORTES, "Deporte que consiste en disparar a un blanco."));
        this.listaPalabras.add(new Palabra("arqueria", Categorias.DEPORTES, "Deporte que consiste en disparar flechas con un arco."));
        this.listaPalabras.add(new Palabra("billar", Categorias.DEPORTES, "Juego de mesa que se juega golpeando bolas con un taco."));
        this.listaPalabras.add(new Palabra("polo", Categorias.DEPORTES, "Deporte de equipo montado a caballo."));
        this.listaPalabras.add(new Palabra("cricket", Categorias.DEPORTES, "Deporte de equipo muy популярен en Inglaterra."));
        this.listaPalabras.add(new Palabra("hockey", Categorias.DEPORTES, "Deporte que se juega con un stick y un disco o pelota."));
        this.listaPalabras.add(new Palabra("formula1", Categorias.DEPORTES, "Competición de automóviles de carreras."));
        this.listaPalabras.add(new Palabra("rally", Categorias.DEPORTES, "Competición de automóviles en pista."));
        this.listaPalabras.add(new Palabra("yoga", Categorias.DEPORTES, "Práctica mente-cuerpo mediante posturas y meditación."));
        this.listaPalabras.add(new Palabra("triatlon", Categorias.DEPORTES,"Competencia que combina natación, ciclismo y carrera."));
        this.listaPalabras.add(new Palabra("motocross", Categorias.DEPORTES,"Carrera de motocicletas en terrenos irregulares."));
         
    }
    /**
     * Selecciona una palabra aleatoria de la lista de palabras disponibles.
     * Utiliza la clase Random para generar un índice aleatorio.
     */
    private void palabraRandom() {

        if(listaPalabras.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(
                null,
                "¡Felicidades! Has completado todas las palabras."
            );
            System.exit(0);
        }

        Random rnd = new Random();
        int indice = rnd.nextInt(listaPalabras.size());
        palabraOculta = listaPalabras.get(indice);
        listaPalabras.remove(indice);

    }
    /**
     * Genera la representación de la palabra en guiones bajos.
     * Crea un array de caracteres del tamaño de la palabra oculta,
     * inicializándolos todos con '_' para representar las letras ocultas.
     * @return Cadena de texto con los guiones separados por espacios.
     */
    public String guiones() {
        String palabra = palabraOculta.getPalabra();
        palabraGuiones = new char[palabra.length()];
        String texto = "";

        for (int i = 0; i < palabraGuiones.length; i++) {
            palabraGuiones[i] = '_';
            texto += "_ ";
        }
        return texto;
    }  
    /**
     * Muestra el estado actual de la palabra con las letras adivinadas y los guiones bajos.
     * @return Cadena que representa el progreso del jugador en adivinar la palabra.
     */
    public String mostrarPalabra() {
        String texto = "";

        for(char c : palabraGuiones) {
            texto += c + " ";
        }
        return texto;
    }
    /**
     * Verifica si la letra ingresada por el jugador está presente en la palabra oculta.
     * Si la letra es correcta, la revela en la posición correspondiente.
     * Si la letra es incorrecta, resta puntos y reduce una vida al jugador.
     * @param letra Carácter que el jugador desea adivinar.
     */
    public void verificarLetra(char letra){

        if(palabraOculta.adivinarLetra(letra)){
            String palabra = palabraOculta.getPalabra();
            puntos = puntos + 10;

            for(int i = 0; i < palabra.length(); i++){

                if(palabra.charAt(i) == letra){
                    palabraGuiones[i] = letra;
                }
            }

            // Verificar si completó la palabra
            if(completoPalabra()){
                palabrasCompletadas++;
            }

        } else {

            puntos = puntos - 5;

            if(puntos < 0){
                puntos = 0;
            }

            jugador1.perderVida();

            if(jugador1.getVidas() == 0){
                jugando = false;
            }
        }
    }
    /**
     * Verifica si la palabra ha sido completada completamente.
     * Recorre el array de palabras en guiones para verificar si no hay guiones bajos.
     * @return true si la palabra está completa, false si aún hay letras por adivinar.
     */
    private boolean completoPalabra(){

        for(char c : palabraGuiones){

            if(c == '_'){
                return false;
            }
        }

        return true;
    }
    /**
     * Revela una letra aleatoria que aún no ha sido adivinada.
     * Busca la primera posición que contenga un guión bajo y la reemplaza
     * por la letra correcta correspondiente.
     */
    public void getrevelarLetra() {
        String palabra = palabraOculta.getPalabra();

        for(int i = 0; i < palabra.length(); i++) {

            if(palabraGuiones[i] == '_') {
                palabraGuiones[i] = palabra.charAt(i);
                break;
            }
        }
    }
    /**
     * Inicia una nueva ronda con una nueva palabra.
     * Reinicia las vidas del jugador, las pistas utilizadas y selecciona
     * una nueva palabra aleatoria.
     */
    public void nuevaPalabra(){       
        jugador1.reiniciarVidas();
        pistasUsadas = 0;
        palabraRandom();
        guiones();
    }
    /**
     * Reinicia el juego completamente.
     * Restablece los puntos, las pistas utilizadas, las vidas del jugador,
     * selecciona una nueva palabra y marca el juego como activo.
     */
    public void reiniciarJuego(){

        puntos = 0;
        
        jugador1.reiniciarVidas();
        
        palabraRandom();
        guiones();

        jugando = true;
    }
    public void reiniciarPistas() {
        pistasUsadas = 0;
    }
     /**
     * Resta una cantidad específica de puntos al puntaje actual.
     * Verifica que los puntos no queden por debajo de cero.
     * @param cantidad Cantidad de puntos a restar.
     */
    public void restarPuntos(int cantidad){
        puntos -= cantidad;

        if(puntos < 0){
            puntos = 0;
        }
    }
    public void sumarPuntos(int puntosExtra){
        puntos += puntosExtra;
    }
    public int getPalabrasCompletadas() {
        return palabrasCompletadas;
    }
    /**
     * Obtiene los puntos actuales del jugador.
     * @return Valor entero con los puntos acumulados.
     */
    public int getPuntos() {
        return puntos;
    }
    /**
     * Obtiene las vidas restantes del jugador.
     * @return Número de vidas que le quedan al jugador.
     */
    public int getVidas() {
        return jugador1.getVidas();
    }
    /**
     * Obtiene la pista de la categoría de la palabra oculta.
     * @return Cadena con la categoría de la palabra en forma de texto.
     */
    
    public String getpistaCategoria(){
        return palabraOculta.getpistaCategoria().toString();
    }
    /**
     * Obtiene la pista escrita de la palabra oculta.
     * @return Cadena con la descripción o pista de la palabra.
     */
    public String getpistaEscrita(){ 
        return palabraOculta.getpistaEscrita();
    }
     /**
     * Registra el uso de una pista por parte del jugador.
     * Incrementa el contador de pistas utilizadas.
     */
    public void usarPista() {
        pistasUsadas++;
    }
    /**
     * Obtiene la cantidad de pistas utilizadas hasta el momento.
     * @return Número entero de pistas ya usadas.
     */
    public int getPistasUsadas() {
        return pistasUsadas;
    }
    /**
     * Verifica si el jugador aún puede usar más pistas.
     * Compara las pistas utilizadas con el máximo permitido.
     * @return true si aún puede usar pistas, false siReachó el límite.
     */
    public boolean puedeUsarPista() {
        return pistasUsadas < maxPistas;
    }
    /**
     * Obtiene la palabra oculta completa.
     * Útil para mostrar la palabra cuando el jugador pierde o gana.
     * @return Cadena con la palabra a adivinar.
     */
    public String PalabraOculta() {
        return palabraOculta.getPalabra();
    }  
}