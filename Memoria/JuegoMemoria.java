package Memoria;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


public class JuegoMemoria extends JFrame implements ActionListener {
    private Tablero tablero;
    private JButton[] botones;
    private int primeraCartaIndex = -1;
    private int segundaCartaIndex = -1;
    private int paresEncontrados = 0;
    private String nombreJugador;
    private Timer cronometro;
    private long startTime;
    private int movimientos; 

    private JPanel panelSuperior;
    private JLabel jugadorLabel;
    private JLabel tiempoLabel;
    private JLabel movimientosLabel;
    private JButton reiniciarButton;

    private List<RegistroJugador> registros;
    private String nivel; // almacena el nivel
    private String temas; // almacena el tema (hobbies, argentino, comidas, frutas)
    private int puntuacion;
    private static MusicaFondo musicaFondo; // reproducir la música de fondo


    public JuegoMemoria(String nombreJugador, List<String> emojis, String nivel, String temas, int puntuacion, List<RegistroJugador> registros) {
        this.nombreJugador = nombreJugador;
        this.movimientos = 0;
        this.tablero = new Tablero(emojis);
        this.botones = new JButton[emojis.size() * 2];
        this.registros = registros;
        this.nivel = nivel;
        this.temas = temas;
        this.puntuacion = puntuacion;


        panelSuperior = new JPanel(new GridLayout(1, 2));
        panelSuperior.setBackground(new Color(255, 150, 200)); // Color de fondo del panel superior (rosa)
        jugadorLabel = new JLabel("JUGADOR: " + nombreJugador);
        jugadorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        jugadorLabel.setForeground(Color.CYAN);
        panelSuperior.add(jugadorLabel);
        tiempoLabel = new JLabel("TIEMPO: 0 segundos");
        tiempoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        tiempoLabel.setForeground(Color.CYAN);
        panelSuperior.add(tiempoLabel);
        movimientosLabel = new JLabel("MOVIMIENTOS: 0");
        movimientosLabel.setHorizontalAlignment(SwingConstants.CENTER);
        movimientosLabel.setForeground(Color.CYAN);
        panelSuperior.add(movimientosLabel);
        reiniciarButton = new JButton("𝚁𝙴𝙸𝙽𝙸𝙲𝙸𝙰𝚁 𝙹𝚄𝙴𝙶𝙾");
        reiniciarButton.addActionListener(this);
        panelSuperior.add(reiniciarButton);

        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelJuego = new JPanel();
        panelJuego.setLayout(new GridLayout((int) Math.sqrt(botones.length), (int) Math.sqrt(botones.length)));
        panelJuego.setBackground(new Color(102, 51, 153));
        
        for (int i = 0; i < botones.length; i++) {
            botones[i] = new JButton();
            botones[i].setFont(new Font("Lucida Sans Unicode", Font.PLAIN, 50));
            botones[i].setActionCommand(String.valueOf(i));
            botones[i].addActionListener(this);
            panelJuego.add(botones[i]);

            // Configura el icono del dorso para todos los botones
            ImageIcon dorsoIcon = new ImageIcon(getClass().getResource("/Recursos/Carta.png")); 
            botones[i].setIcon(dorsoIcon);
            botones[i].setDisabledIcon(dorsoIcon); 

            panelJuego.add(botones[i]);
        }

        add(panelJuego, BorderLayout.CENTER);

        setTitle("Juego de Memoria - Jugador: " + nombreJugador);
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        startTime = System.currentTimeMillis();
        iniciarContadorTiempo();

        // música de fondo
        if (musicaFondo == null) {
            musicaFondo = new MusicaFondo("/Recursos/MusicaFondo.wav");
            musicaFondo.iniciar();
        }
    }

    private void iniciarContadorTiempo() {
        cronometro = new Timer(500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long tiempoTranscurrido = (System.currentTimeMillis() - startTime) / 1000;
                long minutos = tiempoTranscurrido / 60;
                long segundos = tiempoTranscurrido % 60;
                tiempoLabel.setText(String.format("Tiempo: %02d:%02d", minutos, segundos));
            }
        });
        cronometro.start();
    }

    private void actualizarBotones() {
        for (int i = 0; i < botones.length; i++) {
            Carta carta = tablero.getCarta(i);
            if (carta.estaDescubierta()) {
                botones[i].setText(carta.getEmoji());
                botones[i].setIcon(null); 
            } else {
                botones[i].setIcon(new ImageIcon(getClass().getResource("/Recursos/Carta.png"))); 
                botones[i].setText("");
            }
        }
        movimientosLabel.setText("Movimientos: " + movimientos);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == reiniciarButton) {
            confirmarReinicio();
        } else {
            int index = Integer.parseInt(e.getActionCommand());
            Carta cartaSeleccionada = tablero.getCarta(index);

            if (cartaSeleccionada.estaDescubierta()) {
                return;
            }

            if (primeraCartaIndex == -1) {
                primeraCartaIndex = index;
                cartaSeleccionada.setDescubierta(true);
                actualizarBotones();
            } else if (segundaCartaIndex == -1) {
                segundaCartaIndex = index;
                cartaSeleccionada.setDescubierta(true);
                movimientos++;
                actualizarBotones();

                if (tablero.getCarta(primeraCartaIndex).getEmoji().equals(cartaSeleccionada.getEmoji())) {
                    paresEncontrados++;
                    primeraCartaIndex = -1;
                    segundaCartaIndex = -1;

                    if (paresEncontrados == botones.length / 2) {
                        cronometro.stop();
                        mostrarMensajeFelicitaciones();
                    }
                } else {
                    cronometro = new Timer(1000, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            tablero.getCarta(primeraCartaIndex).setDescubierta(false);
                            tablero.getCarta(segundaCartaIndex).setDescubierta(false);
                            primeraCartaIndex = -1;
                            segundaCartaIndex = -1;
                            actualizarBotones();
                            cronometro.stop();
                        }
                    });
                    cronometro.start();
                }
            }
        }
    }
    private void confirmarReinicio() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de querer reiniciar el juego?",
                "Confirmar reinicio",
                JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            reiniciarJuego();
        }
    }

    private void reiniciarJuego() {
        tablero.reiniciar();
        paresEncontrados = 0;
        primeraCartaIndex = -1;
        segundaCartaIndex = -1;
        movimientos = 0; // Reinicia los movimientos
        actualizarBotones();
        movimientosLabel.setText("Movimientos: 0"); 
        startTime = System.currentTimeMillis();
        cronometro.restart();
    }

    private void mostrarMensajeFelicitaciones() {
        puntuacion = calcularPuntuacion();
        JButton guardarRegistroButton = new JButton("Guardar Registro");
        guardarRegistroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long tiempoTotal = (System.currentTimeMillis() - startTime) / 1000;
                String tiempo = String.format("%02d:%02d", tiempoTotal / 60, tiempoTotal % 60); 
                registros.add(new RegistroJugador(nombreJugador, movimientos, tiempo, nivel, temas, puntuacion)); // Guarda el registro del jugador
                JOptionPane.showMessageDialog(null, "Registro guardado exitosamente.");
                guardarRegistroButton.setEnabled(false); // Desactiva el botón después de guardar
            }
        });
        JButton volverInicioButton = new JButton("Volver al inicio");
        volverInicioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (guardarRegistroButton.isEnabled()) {
                    JOptionPane.showMessageDialog(null,
                        "Debe guardar su registro antes de volver al inicio.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                } else {
                dispose();
                SwingUtilities.invokeLater(() -> new MenuDeInicio(registros));
                }
            }
        });

        Object[] options = {guardarRegistroButton, volverInicioButton};;
        JOptionPane.showOptionDialog(this,
        String.format("¡Felicidades %s! Has ganado en %s. Movimientos: %s Puntuación: %d", 
                nombreJugador, tiempoLabel.getText(), movimientos, puntuacion),
            "¡FELICIDADES!",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]);
        }

        private int calcularPuntuacion() {
            int maxMovimientos = 0;
            int midMovimientos = 0;
            int minPuntuacion = 10;
            int midPuntuacion = 50;
            int maxPuntuacion = 100;
            switch (botones.length) {
                case 16: // Nivel Fácil
                    maxMovimientos = 15;
                    midMovimientos = 20;
                    break;
                case 24: // Nivel Intermedio 
                    maxMovimientos = 25;
                    midMovimientos = 30;
                    break;
                case 36: // Nivel Dificil
                    maxMovimientos = 40;
                    midMovimientos = 50;
                    break;
                default:
                    return 0;
        }

        if (movimientos <= maxMovimientos) {
            return maxPuntuacion;
        } else if (movimientos <= midMovimientos) {
            return midPuntuacion;
        } else {
            return minPuntuacion;
        }
    }
}
