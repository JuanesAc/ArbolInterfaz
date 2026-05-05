package org.example;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.Timer;

public class PanelArbol extends JPanel {

    private final ArbolBST arbol;
    private final Set<Integer> highlighted = new HashSet<>();
    private Timer animTimer;

    // Colores
    static final Color BG        = new Color(0x1c1b19);
    static final Color NODE      = new Color(0x4f98a3);
    static final Color NODE_HL   = new Color(0xe8af34);
    static final Color NODE_BLUE = new Color(0x5591c7);
    static final Color NODE_PURP = new Color(0xa86fdf);
    static final Color EDGE      = new Color(0x5a5957);
    static final Color TEXT_NODE = new Color(0x171614);
    static final Color TEXT_EMPT = new Color(0x5a5957);

    private Color currentColor = NODE;

    public PanelArbol(ArbolBST arbol) {
        this.arbol = arbol;
        setBackground(BG);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (arbol.estaVacio()) {
            g2.setColor(TEXT_EMPT);
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            String msg = "Árbol vacío — agrega datos o carga el árbol del ejercicio";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
            return;
        }
        drawNode(g2, arbol.getRaiz(), getWidth() / 2, 50, getWidth() / 4);
    }

    private void drawNode(Graphics2D g2, Nodo n, int x, int y, int offset) {
        if (n == null) return;
        boolean hl = highlighted.contains(n.dato);
        int R = 22;

        if (n.izq != null) {
            g2.setColor(EDGE); g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(x, y, x - offset, y + 70);
            drawNode(g2, n.izq, x - offset, y + 70, Math.max(offset / 2, 20));
        }
        if (n.der != null) {
            g2.setColor(EDGE); g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(x, y, x + offset, y + 70);
            drawNode(g2, n.der, x + offset, y + 70, Math.max(offset / 2, 20));
        }

        // Halo highlight
        if (hl) {
            g2.setColor(new Color(0xe8af34, false) {
                { }
                @Override public int getRGB() { return 0x55e8af34; }
            });
            Color halo = new Color(232, 175, 52, 80);
            g2.setColor(halo);
            g2.fillOval(x - R - 7, y - R - 7, (R + 7) * 2, (R + 7) * 2);
        }

        // Nodo
        Color fill = hl ? NODE_HL : currentColor;
        g2.setColor(fill);
        g2.fillOval(x - R, y - R, R * 2, R * 2);
        g2.setColor(fill.darker());
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x - R, y - R, R * 2, R * 2);

        // Texto
        g2.setColor(TEXT_NODE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        FontMetrics fm = g2.getFontMetrics();
        String s = String.valueOf(n.dato);
        g2.drawString(s, x - fm.stringWidth(s) / 2, y + fm.getAscent() / 2 - 1);
    }

    public void animarRecorrido(List<Integer> seq, Color color) {
        if (animTimer != null) animTimer.cancel();
        highlighted.clear();
        currentColor = color;
        animTimer = new Timer();
        for (int i = 0; i < seq.size(); i++) {
            final int val  = seq.get(i);
            final int prev = i > 0 ? seq.get(i - 1) : -1;
            long delay = i * 450L;
            animTimer.schedule(new java.util.TimerTask() {
                @Override public void run() {
                    if (prev != -1) highlighted.remove(prev);
                    highlighted.add(val);
                    SwingUtilities.invokeLater(() -> repaint());
                }
            }, delay);
        }
        long finalDelay = seq.size() * 450L + 600;
        animTimer.schedule(new java.util.TimerTask() {
            @Override public void run() {
                highlighted.clear();
                SwingUtilities.invokeLater(() -> repaint());
            }
        }, finalDelay);
    }

    public void resaltarNodo(int val) {
        if (animTimer != null) animTimer.cancel();
        highlighted.clear();
        highlighted.add(val);
        repaint();
        animTimer = new Timer();
        animTimer.schedule(new java.util.TimerTask() {
            @Override public void run() {
                highlighted.clear();
                SwingUtilities.invokeLater(() -> repaint());
            }
        }, 1500);
    }

    public void limpiarHighlight() {
        if (animTimer != null) animTimer.cancel();
        highlighted.clear();
        currentColor = NODE;
        repaint();
    }
}
