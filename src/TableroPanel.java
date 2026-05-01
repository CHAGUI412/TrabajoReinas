import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.Arrays;

import javax.swing.JPanel;

public class TableroPanel extends JPanel {

    private int[] reinas;
    private int filaInicial;
    private int columnaInicial;

    public TableroPanel() {
        reinas = new int[8];
        Arrays.fill(reinas, -1);
        filaInicial = -1;
        columnaInicial = -1;
        setPreferredSize(new Dimension(560, 560));
    }

    public void actualizarTablero(int[] nuevasReinas, int filaInicial, int columnaInicial) {
        this.reinas = nuevasReinas.clone();
        this.filaInicial = filaInicial;
        this.columnaInicial = columnaInicial;
        repaint();
    }

    public void limpiar() {
        Arrays.fill(reinas, -1);
        filaInicial = -1;
        columnaInicial = -1;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int tamCasilla = Math.min(getWidth(), getHeight()) / 8;
        int anchoTablero = tamCasilla * 8;
        int altoTablero = tamCasilla * 8;
        int xInicial = (getWidth() - anchoTablero) / 2;
        int yInicial = (getHeight() - altoTablero) / 2;

        for (int fila = 0; fila < 8; fila++) {
            for (int columna = 0; columna < 8; columna++) {
                if ((fila + columna) % 2 == 0) {
                    g.setColor(new Color(240, 217, 181));
                } else {
                    g.setColor(new Color(181, 136, 99));
                }

                int x = xInicial + columna * tamCasilla;
                int y = yInicial + fila * tamCasilla;

                g.fillRect(x, y, tamCasilla, tamCasilla);

                g.setColor(Color.BLACK);
                g.drawRect(x, y, tamCasilla, tamCasilla);

                if (reinas[fila] == columna) {
                    if (fila == filaInicial && columna == columnaInicial) {
                        g.setColor(Color.RED);
                    } else {
                        g.setColor(Color.BLACK);
                    }

                    g.setFont(new Font("Arial", Font.BOLD, tamCasilla / 2));
                    String texto = "Q";
                    FontMetrics fm = g.getFontMetrics();

                    int textoX = x + (tamCasilla - fm.stringWidth(texto)) / 2;
                    int textoY = y + ((tamCasilla - fm.getHeight()) / 2) + fm.getAscent();

                    g.drawString(texto, textoX, textoY);
                }
            }
        }
    }
}