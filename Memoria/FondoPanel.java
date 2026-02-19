package Memoria;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

public class FondoPanel extends JPanel {
    private Image imagenFondo;

    public FondoPanel(Image imagenFondo) {
        this.imagenFondo = imagenFondo;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenFondo != null) {
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
