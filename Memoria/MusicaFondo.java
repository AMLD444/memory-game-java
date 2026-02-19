package Memoria;

import javax.sound.sampled.*;
import java.io.IOException;

public class MusicaFondo {
    private Clip clip;

    public MusicaFondo(String rutaMusica) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResourceAsStream(rutaMusica));
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Reproduce la música de fondo de forma continua
        } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
            e.printStackTrace();
        }
    }

    public void iniciar() {
        if (clip != null) {
            clip.start();
        }
    }

    public void detener() {
        if (clip != null) {
            clip.stop();
        }
    }
}
