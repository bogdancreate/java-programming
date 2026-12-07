/**
 * Homage to Homage to the Square
 *
 * Recursively draw nested squares in the style of Josef Albers
 */

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.Color;
import javax.swing.JFrame;

public class HomageStarter extends Canvas {

    private final int WIDTH = 400;
    private final int HEIGHT = 400;

    /**
     * Constructor -- set the drawing surface's size
     */
    public HomageStarter() {
        setSize(WIDTH, HEIGHT);
    }

    /**
     * Recursively draw nested squares
     *
     * @param g The Graphics object for the drawing surface
     * @param count Number of squares to draw
     * @param x Starting x position
     * @param y Starting y position
     * @param size Starting square side length
     */
    public void drawSquares(Graphics g, int count, int x, int y,
                            int size) {
        //Basisfall
        if (count == 0) return;

        float rot = (float) Math.random();
        float gruen = (float) Math.random();
        float blau = (float) Math.random();

        g.setColor(new Color(rot, gruen, blau));

        //Quadrat zeichnen
        g.fillRect(x, y, size, size);

        //Neue Parameter berechnen
        int nextSize = size * 3 / 4;
        int nextX = x + size / 8;
        int nextY = y + size / 6;

        //Rekursiver Aufruf
        drawSquares(g, count - 1, nextX, nextY, nextSize);
    }

    /**
     * Paint the surface
     *
     * @param g Graphics object for the drawable surface
     */
    public void paint(Graphics g) {
        drawSquares(g, 8, 50, 50, 300);
    }

    /**
     * Main
     */
    public static void main(String[] args) {

        // Construct the driver object
        HomageStarter h = new HomageStarter();

        // Create a JFrame and attach the driver to it
        // These steps are required to make the window visible
        JFrame frame = new JFrame();
        frame.add(h);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        h.repaint();
    }
}