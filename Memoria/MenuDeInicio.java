package Memoria;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuDeInicio extends JFrame implements ActionListener {
    private JTextField txtnomjugador;
    private List<RegistroJugador> registros = new ArrayList<>(); 

    public MenuDeInicio() {
        this(new ArrayList<>()); // Constructor que inicializa una lista vacía de registros
    }
    
    private static final List<List<String>> TEMAS = List.of(
        List.of("🍎", "🍊", "🍌", "🍉", "🍇", "🍓", "🍒", "🍑", "🍐", "🍋", "🥭", "🍍", "🥝", "🍅", "🥥", "🍈", "🥑", "🍏"), // Frutas
        List.of("💙🤍", "🍮", "🥐", "🥟", "💃", "🥩", "🧉", "⚽", "🦙", "🌞", "🍷", "🏟️", "🐄", "🎶", "🏖️", "🍿", "🧀", "🍾" ), // Argentino
        List.of("🍦", "🍣", "🌮", "🍟", "🌭", "🍔", "🍕", "🍝", "🥪", "🌯", "🥗", "🍩", "🍪", "🍰", "🍫", "🥞", "🍭", "🍧"), // Comidas
        List.of("🎨", "📚", "🎮", "🎸", "🎤", "🎭", "🚴", "🏋️", "🎯", "🏓", "🏸", "🏀", "🎣", "🏕️", "🎳", "🍿", "🎲", "⛳")  //  hobbies
    );

    public MenuDeInicio(List<RegistroJugador> registros) {
        this.registros = registros;
        setTitle("Juego de Memoria");
        setSize(1000, 800); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Look and Feel Nimbus (apariencia y comportamiento de las GUI)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        //Imagen de fondo
        ImageIcon icono = new ImageIcon("Recursos/FondoMenu2.jpg");
        Image imagenFondo = icono.getImage();
        FondoPanel panelFondo = new FondoPanel(imagenFondo);
        panelFondo.setLayout(null); 

        // Etiqueta principal
        JLabel etiquetaPrincipal = new JLabel("𝙹𝚄𝙴𝙶𝙾 𝙳𝙴 𝙼𝙴𝙼𝙾𝚁𝙸𝙰");
        etiquetaPrincipal.setBounds(380, 40, 250, 60);
        etiquetaPrincipal.setFont(new Font("Berlin Sans FB", Font.PLAIN, 27));
        etiquetaPrincipal.setForeground(Color.MAGENTA);
        etiquetaPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
        panelFondo.add(etiquetaPrincipal);

        // Etiqueta para nombre de jugador
        JLabel etiquetaNombre = new JLabel("𝙽𝙾𝙼𝙱𝚁𝙴 𝙳𝙴 𝙹𝚄𝙶𝙰𝙳𝙾𝚁");
        etiquetaNombre.setBounds(370, 250, 250, 40);
        etiquetaNombre.setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 20));
        etiquetaNombre.setForeground(Color.CYAN);
        etiquetaNombre.setHorizontalAlignment(SwingConstants.CENTER);
        panelFondo.add(etiquetaNombre);

        // Campo de texto para nombre de jugador
        txtnomjugador = new JTextField();
        txtnomjugador.setBounds(300, 300, 400, 40);
        txtnomjugador.setHorizontalAlignment(JTextField.CENTER);
        txtnomjugador.setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 20));
        txtnomjugador.setBorder(new LineBorder(Color.CYAN, 2));
        panelFondo.add(txtnomjugador);

        // Panel para botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBounds(300, 400, 400, 320);
        panelBotones.setOpaque(false); // Hace transparente el panel de botones
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelBotones.setBorder(new EmptyBorder(40, 40, 40, 40)); //Márgenes

        // Botón iniciar juego
        JButton iniciarjuego = new JButton("𝙸𝙽𝙸𝙲𝙸𝙰𝚁 𝙹𝚄𝙴𝙶𝙾");
        estilizarBoton(iniciarjuego, "Recursos/StartIcon.png");
        iniciarjuego.setActionCommand("Iniciar Juego");
        panelBotones.add(iniciarjuego);

        // Botón créditos
        JButton creditos = new JButton("𝙲𝚁𝙴𝙳𝙸𝚃𝙾𝚂");
        estilizarBoton(creditos, "");
        creditos.setActionCommand("Creditos");
        panelBotones.add(creditos);

        // Botón ver registros
        JButton verRegistrosButton = new JButton("𝚅𝙴𝚁 𝚁𝙴𝙶𝙸𝚂𝚃𝚁𝙾𝚂");
        estilizarBoton(verRegistrosButton, "");
        verRegistrosButton.setActionCommand("Ver Registros");
        panelBotones.add(verRegistrosButton); 

        // Botón salir
        JButton salir = new JButton("𝚂𝙰𝙻𝙸𝚁");
        estilizarBoton(salir, "");
        salir.setActionCommand("Salir");
        panelBotones.add(salir);

        panelFondo.add(panelBotones);

        // Agrega el panel con la imagen de fondo al JFrame
        setContentPane(panelFondo);
        setVisible(true);
    }

    private void estilizarBoton(JButton boton, String iconoPath) {
        boton.setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 15));
        boton.setIcon(new ImageIcon(iconoPath));
        boton.setFocusPainted(false);
        boton.setForeground(Color.black);
        boton.setBackground(Color.LIGHT_GRAY);
        boton.setBorder(new LineBorder(Color.CYAN, 2));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "Iniciar Juego" -> {
                String nombreJugador = txtnomjugador.getText().trim().toUpperCase();
                if (nombreJugador.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, ingresa tu nombre.");
                } else {
                    seleccionarTemaYNivel(nombreJugador);
                    dispose();
                }
            }
            case "Creditos" -> mostrarCreditos();
            case "Ver Registros" -> mostrarRegistros();
            case "Salir" -> confirmarSalida();
        }
    }

    private void mostrarCreditos() {
        JOptionPane.showMessageDialog(this, "Universidad de Belgrano\n"
             + " Estudiantes: Barreiro Martina y Di Meglio Abigail.\n "
             + "Carrera: Ingeniería en Informática."
             + "\n Proyecto: Juego de Memoria."
             + "\n Prof Encargado: Diana Cicinelli y Patricia Daitter"
             + "\n "
             + "\n "
             + "\n El ´juego de memoria´, también conocido como Memory Game, es un"
             + "\n juego de cartas donde el objetivo principal es encontrar pares de"
             + "\n cartas idénticas. Los jugadores interactuan con una interfaz gráfica"
             + "\n donde pueden seleccionar temas como frutas, comidas, hobbies, etc."
             + "\n Cada tema tiene un conjunto de emojis que representan las cartas,"
             + "\n ademas el juego ofrece varios niveles de dificultad que varían en"
             + "\n el número de cartas. Los jugadores pueden registrar sus puntajes y"
             + "\n tiempos, y pueden competir por mejorar sus habilidades de memoria"
             + "\n y concentración."
             + "\n Este tipo de juego es popular por su simplicidad y por ser un desafío"
             + "\n divertido para jugadores de todas las edades, además de ser una gran"
             + "\n manera de mejorar la memoria y la agudeza mental.");
    }

    private void mostrarRegistros() {
        if (registros.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay registros disponibles.");
            return;
        }
    
        String[] columnas = {"Nombre", "Movimientos", "Tiempo", "Nivel", "Tema", "Puntuación"};
        Object[][] datos = new Object[registros.size()][columnas.length];
        for (int i = 0; i < registros.size(); i++) {
            RegistroJugador registro = registros.get(i);
            datos[i][0] = registro.getNombreJugador();
            datos[i][1] = registro.getMovimientos();
            datos[i][2] = registro.getTiempo();
            datos[i][3] = registro.getNivel();
            datos[i][4] = registro.getTemas();
            datos[i][5] = registro.getPuntuacion();
        }
    
        JTable tablaRegistros = new JTable(datos, columnas);
        tablaRegistros.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(tablaRegistros);
    
        JOptionPane.showMessageDialog(this, scrollPane, "Registros de Juegos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void seleccionarTemaYNivel(String nombreJugador) {
        String[] temas = {"Frutas", "Argentino", "Comidas", "Hobbies"};
        int temaSeleccionado = JOptionPane.showOptionDialog(this, "Selecciona el tema del juego", "Juego de Memoria",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, temas, temas[0]);

        List<String> emojis = new ArrayList<>();
        switch (temaSeleccionado) {
            case 0 -> emojis.addAll(TEMAS.get(0));
            case 1 -> emojis.addAll(TEMAS.get(1));
            case 2 -> emojis.addAll(TEMAS.get(2));
            case 3 -> emojis.addAll(TEMAS.get(3));
            default -> {
                JOptionPane.showMessageDialog(this, "Opción no válida. Se seleccionará el tema 'Frutas' por defecto.");
                emojis.addAll(TEMAS.get(0));
            }
        }
        seleccionarNivelDificultad(nombreJugador, emojis, temas[temaSeleccionado]);
    }

    private void seleccionarNivelDificultad(String nombreJugador, List<String> emojis, String temas) {
        String[] niveles = {"Fácil", "Intermedio", "Difícil"};
        int nivelSeleccionado = JOptionPane.showOptionDialog(this, "Selecciona el nivel de dificultad", "Juego de Memoria",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, niveles, niveles[0]);

        int numeroDeCartas;
        String nivel;
        switch (nivelSeleccionado) {
            case 0:
                numeroDeCartas = 8; 
                nivel = "Fácil";
                break;
            case 1:
                numeroDeCartas = 12;
                nivel= "Intermedio";
                break;
            case 2:
                numeroDeCartas = 18;
                nivel = "Difícil";
                break;
            default:
                JOptionPane.showMessageDialog(this, "Opción no válida. Se seleccionará el nivel 'Fácil' por defecto.");
                numeroDeCartas = 8;
                nivel = "Facil";
                break;
        }
        Collections.shuffle(emojis);
        new JuegoMemoria(nombreJugador, emojis.subList(0, numeroDeCartas), nivel, temas, numeroDeCartas, registros);
    }

    private void confirmarSalida() {
        int confirm = JOptionPane.showOptionDialog(this, "¿Estás seguro de que deseas salir?", "Confirmación",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
    