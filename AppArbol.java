package org.example;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class AppArbol extends JFrame {

    private final ArbolBST arbol = new ArbolBST();
    private PanelArbol     panelArbol;
    private JTextField     txtDato;
    private JLabel         lblResultado;
    private JPanel         panelNodos;
    private JLabel         stPeso, stAltura, stHojas, stMenor, stMayor;

    // Colores
    static final Color C_BG      = new Color(0x171614);
    static final Color C_SURFACE = new Color(0x1c1b19);
    static final Color C_SURF2   = new Color(0x201f1d);
    static final Color C_BORDER  = new Color(0x393836);
    static final Color C_TEXT    = new Color(0xcdccca);
    static final Color C_MUTED   = new Color(0x797876);
    static final Color C_PRIMARY = new Color(0x4f98a3);
    static final Color C_GOLD    = new Color(0xe8af34);
    static final Color C_BLUE    = new Color(0x5591c7);
    static final Color C_PURPLE  = new Color(0xa86fdf);
    static final Color C_SUCCESS = new Color(0x6daa45);
    static final Color C_ERROR   = new Color(0xd163a7);

    public AppArbol() {
        setTitle("Árbol Binario de Búsqueda — Java Swing");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1120, 700);
        setMinimumSize(new Dimension(820, 560));
        setLocationRelativeTo(null);
        getContentPane().setBackground(C_BG);
        setLayout(new BorderLayout());

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildCenter(),  BorderLayout.CENTER);

        cargarEjercicio();
    }

    // ══════════════════════════════════════════════════════
    //  HEADER
    // ══════════════════════════════════════════════════════
    private JPanel buildHeader() {
        JLabel title = label("  Árbol Binario de Búsqueda", 16, Font.BOLD, C_TEXT);
        JLabel sub   = label("  BST — Java Swing", 11, Font.PLAIN, C_MUTED);
        JPanel left  = new JPanel(new GridLayout(2, 1));
        left.setBackground(C_SURFACE);
        left.add(title); left.add(sub);

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(C_SURFACE);
        hdr.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, C_BORDER));
        hdr.setPreferredSize(new Dimension(0, 52));
        hdr.add(left, BorderLayout.WEST);
        return hdr;
    }

    // ══════════════════════════════════════════════════════
    //  SIDEBAR
    // ══════════════════════════════════════════════════════
    private JScrollPane buildSidebar() {
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBackground(C_SURFACE);
        side.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, C_BORDER));

        // Entrada
        txtDato = new JTextField();
        txtDato.setBackground(new Color(0x1d1c1a));
        txtDato.setForeground(C_TEXT);
        txtDato.setCaretColor(C_PRIMARY);
        txtDato.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDato.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_BORDER),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        txtDato.addActionListener(e -> accion("agregar"));

        JPanel gridDato = new JPanel(new GridLayout(1, 2, 6, 0));
        gridDato.setOpaque(false);
        gridDato.add(btn(" Agregar", C_PRIMARY, new Color(0x171614), false, "agregar"));
        gridDato.add(btn(" Eliminar", C_ERROR, Color.WHITE, true, "eliminar"));

        JPanel entryPanel = new JPanel(new BorderLayout(0, 6));
        entryPanel.setOpaque(false);
        entryPanel.add(txtDato, BorderLayout.NORTH);
        entryPanel.add(gridDato, BorderLayout.CENTER);
        side.add(section("DATO", entryPanel));

        // Recorridos — 3 botones principales
        JPanel recPanel = new JPanel(new GridLayout(4, 1, 0, 6));
        recPanel.setOpaque(false);
        recPanel.add(btnFull("  Inorden  (Izq → Raíz → Der)", C_GOLD, new Color(0x171614), false, "inorden"));
        recPanel.add(btnFull("  Preorden  (Raíz → Izq → Der)", C_BLUE, Color.WHITE, false, "preorden"));
        recPanel.add(btnFull("  Postorden (Izq → Der → Raíz)", C_PURPLE, Color.WHITE, false, "postorden"));
        recPanel.add(btnFull("  Amplitud (BFS)", C_MUTED, Color.WHITE, true, "amplitud"));
        side.add(section("RECORRIDOS DEL ÁRBOL", recPanel));

        // Consultas
        String[][] cmds = {
                {"Existe","existe"},  {"Nivel","nivel"},
                {"Peso","peso"},       {"Altura","altura"},
                {"Hojas","hojas"},     {"¿Vacío?","vacio"},
                {"Menor","menor"},     {"Mayor","mayor"}
        };
        JPanel grid = new JPanel(new GridLayout(4, 2, 6, 6));
        grid.setOpaque(false);
        for (String[] c : cmds)
            grid.add(btn(c[0], C_SURF2, C_TEXT, true, c[1]));
        side.add(section("CONSULTAS", grid));

        // Árbol
        JPanel arbolPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        arbolPanel.setOpaque(false);
        arbolPanel.add(btnFull("Cargar Árbol del Ejercicio", C_PRIMARY, new Color(0x171614), false, "_cargar"));
        arbolPanel.add(btnFull(" Borrar Árbol", C_ERROR, Color.WHITE, true, "borrar"));
        side.add(section("ÁRBOL", arbolPanel));

        // Espaciador
        JPanel spacer = new JPanel(); spacer.setBackground(C_SURFACE);
        side.add(spacer);

        JScrollPane sp = new JScrollPane(side);
        sp.setPreferredSize(new Dimension(265, 0));
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(12);
        return sp;
    }

    // ══════════════════════════════════════════════════════
    //  CENTRO
    // ══════════════════════════════════════════════════════
    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(C_BG);

        // Tabs
        center.add(buildTabs(), BorderLayout.NORTH);

        // Stats
        JPanel statsAndCanvas = new JPanel(new BorderLayout());
        statsAndCanvas.setBackground(C_BG);
        statsAndCanvas.add(buildStats(), BorderLayout.NORTH);

        // Canvas
        panelArbol = new PanelArbol(arbol);
        statsAndCanvas.add(panelArbol, BorderLayout.CENTER);

        center.add(statsAndCanvas, BorderLayout.CENTER);
        center.add(buildResultado(), BorderLayout.SOUTH);
        return center;
    }

    private JPanel buildTabs() {
        JToggleButton t1 = tabBtn("Árbol Principal");
        JToggleButton t2 = tabBtn("Inorden");
        JToggleButton t3 = tabBtn("Preorden");
        ButtonGroup bg = new ButtonGroup();
        bg.add(t1); bg.add(t2); bg.add(t3);
        t1.setSelected(true); styleTabActive(t1); styleTab(t2); styleTab(t3);

        t1.addActionListener(e -> { styleTabActive(t1); styleTab(t2); styleTab(t3); accion("_arbol"); });
        t2.addActionListener(e -> { styleTabActive(t2); styleTab(t1); styleTab(t3); accion("inorden"); });
        t3.addActionListener(e -> { styleTabActive(t3); styleTab(t1); styleTab(t2); accion("preorden"); });

        JPanel tabs = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        tabs.setBackground(C_SURFACE);
        tabs.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, C_BORDER));
        tabs.add(t1); tabs.add(t2); tabs.add(t3);
        return tabs;
    }

    private JPanel buildStats() {
        stPeso   = statVal("0");
        stAltura = statVal("0");
        stHojas  = statVal("0");
        stMenor  = statVal("—");
        stMayor  = statVal("—");

        JPanel stats = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 7));
        stats.setBackground(C_SURF2);
        stats.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, C_BORDER));
        stats.add(statBox("Nodos (Peso)", stPeso));
        stats.add(statBox("Altura",       stAltura));
        stats.add(statBox("Hojas",        stHojas));
        stats.add(statBox("Menor",        stMenor));
        stats.add(statBox("Mayor",        stMayor));
        return stats;
    }

    private JPanel buildResultado() {
        lblResultado = label("Resultado", 10, Font.BOLD, C_MUTED);

        panelNodos = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 2));
        panelNodos.setBackground(C_BG);
        JScrollPane sp = new JScrollPane(panelNodos,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sp.setBorder(null);
        sp.getHorizontalScrollBar().setUnitIncrement(16);
        sp.setBackground(C_BG);

        JPanel res = new JPanel(new BorderLayout(0, 5));
        res.setBackground(C_SURFACE);
        res.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, C_BORDER),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        res.setPreferredSize(new Dimension(0, 78));
        res.add(lblResultado, BorderLayout.NORTH);
        res.add(sp, BorderLayout.CENTER);
        return res;
    }

    // ══════════════════════════════════════════════════════
    //  ACCIONES
    // ══════════════════════════════════════════════════════
    private void accion(String tipo) {
        Integer dato = null;
        String raw = txtDato.getText().trim();
        if (!raw.isEmpty()) {
            try { dato = Integer.parseInt(raw); } catch (NumberFormatException ignored) {}
        }
        boolean necesita = tipo.equals("agregar") || tipo.equals("eliminar")
                || tipo.equals("existe")  || tipo.equals("nivel");
        if (necesita && dato == null) {
            mostrar("⚠  Ingresa un número válido.", null, C_ERROR);
            return;
        }
        switch (tipo) {
            case "agregar" -> {
                if (arbol.existeDato(dato)) { mostrar("⚠  " + dato + " ya existe.", null, C_ERROR); return; }
                arbol.agregar(dato);
                mostrar("Dato " + dato + " agregado.", List.of(dato), C_PRIMARY);
                panelArbol.resaltarNodo(dato);
            }
            case "eliminar" -> {
                if (!arbol.existeDato(dato)) { mostrar("⚠  " + dato + " no existe.", null, C_ERROR); return; }
                arbol.eliminar(dato);
                mostrar("Dato " + dato + " eliminado.", java.util.Collections.emptyList(), C_PRIMARY);
                panelArbol.repaint();
            }
            case "inorden" -> {
                List<Integer> r = arbol.inorden();
                mostrar("Inorden:", r, C_GOLD);
                panelArbol.animarRecorrido(r, PanelArbol.NODE_HL);
            }
            case "preorden" -> {
                List<Integer> r = arbol.preorden();
                mostrar("Preorden:", r, C_BLUE);
                panelArbol.animarRecorrido(r, PanelArbol.NODE_BLUE);
            }
            case "postorden" -> {
                List<Integer> r = arbol.postorden();
                mostrar("Postorden:", r, C_PURPLE);
                panelArbol.animarRecorrido(r, PanelArbol.NODE_PURP);
            }
            case "amplitud" -> {
                List<Integer> r = arbol.imprimirAmplitud();
                mostrar("Amplitud (BFS):", r, C_PRIMARY);
                panelArbol.animarRecorrido(r, PanelArbol.NODE);
            }
            case "existe" -> {
                boolean ex = arbol.existeDato(dato);
                mostrar("¿Existe " + dato + "? → " + (ex ? "SÍ" : "NO"),
                        ex ? List.of(dato) : null, ex ? C_SUCCESS : C_MUTED);
                if (ex) panelArbol.resaltarNodo(dato);
            }
            case "nivel" -> {
                int nv = arbol.obtenerNivel(dato);
                mostrar("Nivel de " + dato + ": " + (nv == -1 ? "No encontrado" : nv),
                        nv != -1 ? List.of(dato) : null, C_PRIMARY);
                if (nv != -1) panelArbol.resaltarNodo(dato);
            }
            case "peso"    -> mostrar("Peso: "    + arbol.obtenerPeso(),    null, C_PRIMARY);
            case "altura"  -> mostrar("Altura: "  + arbol.obtenerAltura(),  null, C_PRIMARY);
            case "hojas"   -> mostrar("Hojas: "   + arbol.contarHojas(),    null, C_PRIMARY);
            case "vacio"   -> mostrar("¿Vacío? → " + (arbol.estaVacio() ? "SÍ" : "NO"), null, C_PRIMARY);
            case "menor"   -> {
                int m = arbol.obtenerNodoMenor();
                mostrar("Nodo menor: " + m, List.of(m), C_PRIMARY);
                panelArbol.resaltarNodo(m);
            }
            case "mayor"   -> {
                int M = arbol.obtenerNodoMayor();
                mostrar("Nodo mayor: " + M, List.of(M), C_PRIMARY);
                panelArbol.resaltarNodo(M);
            }
            case "borrar"  -> {
                arbol.borrarArbol();
                mostrar("Árbol borrado.", null, C_ERROR);
                panelArbol.limpiarHighlight();
            }
            case "_cargar" -> cargarEjercicio();
            case "_arbol"  -> panelArbol.limpiarHighlight();
        }
        actualizarStats();
        if (!List.of("inorden","preorden","postorden","amplitud").contains(tipo))
            panelArbol.repaint();
    }

    private void mostrar(String etiqueta, List<Integer> nums, Color color) {
        lblResultado.setText(etiqueta);
        panelNodos.removeAll();
        if (nums == null || nums.isEmpty()) {
            JLabel l = label(etiqueta, 13, Font.PLAIN, color);
            panelNodos.add(l);
        } else {
            for (int i = 0; i < nums.size(); i++) {
                panelNodos.add(circulo(nums.get(i), color));
                if (i < nums.size() - 1) {
                    JLabel arr = label("→", 10, Font.PLAIN, C_MUTED);
                    panelNodos.add(arr);
                }
            }
        }
        panelNodos.revalidate();
        panelNodos.repaint();
    }

    private JLabel circulo(int val, Color color) {
        JLabel l = new JLabel(String.valueOf(val), SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        l.setForeground(color.equals(C_GOLD) ? new Color(0x171614) : Color.WHITE);
        l.setFont(new Font("Segoe UI", Font.BOLD, 11));
        l.setPreferredSize(new Dimension(32, 32));
        l.setOpaque(false);
        return l;
    }

    private void actualizarStats() {
        stPeso.setText(String.valueOf(arbol.obtenerPeso()));
        stAltura.setText(String.valueOf(arbol.obtenerAltura()));
        stHojas.setText(String.valueOf(arbol.contarHojas()));
        if (!arbol.estaVacio()) {
            stMenor.setText(String.valueOf(arbol.obtenerNodoMenor()));
            stMayor.setText(String.valueOf(arbol.obtenerNodoMayor()));
        } else { stMenor.setText("—"); stMayor.setText("—"); }
    }

    private void cargarEjercicio() {
        arbol.borrarArbol();
        for (int d : new int[]{69,34,32,22,57,61,73,80,77,75,86})
            arbol.agregar(d);
        mostrar("Árbol del ejercicio cargado.", arbol.inorden(), C_PRIMARY);
        actualizarStats();
        panelArbol.limpiarHighlight();
    }

    // ══════════════════════════════════════════════════════
    //  HELPERS UI
    // ══════════════════════════════════════════════════════
    private JButton btn(String txt, Color bg, Color fg, boolean outline, String cmd) {
        JButton b = new JButton(txt);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (outline) {
            b.setBackground(C_SURF2);
            b.setForeground(fg);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(C_BORDER),
                    BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        } else {
            b.setBackground(bg);
            b.setForeground(fg);
            b.setFont(new Font("Segoe UI", Font.BOLD, 12));
            b.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));
        }
        b.setOpaque(true);
        b.addActionListener(e -> accion(cmd));
        return b;
    }

    private JButton btnFull(String txt, Color bg, Color fg, boolean outline, String cmd) {
        JButton b = btn(txt, bg, fg, outline, cmd);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        return b;
    }

    private JToggleButton tabBtn(String txt) {
        JToggleButton b = new JToggleButton(txt);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
        return b;
    }
    private void styleTabActive(JToggleButton b) {
        b.setBackground(new Color(0x4f98a3, false) {{ }}); b.setBackground(new Color(79, 152, 163, 30));
        b.setForeground(C_PRIMARY);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_PRIMARY),
                BorderFactory.createEmptyBorder(3, 12, 3, 12)));
    }
    private void styleTab(JToggleButton b) {
        b.setBackground(C_SURFACE);
        b.setForeground(C_MUTED);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0,0,0,0)),
                BorderFactory.createEmptyBorder(4, 12, 4, 12)));
    }

    private JPanel section(String titulo, JComponent content) {
        JLabel lbl = label(titulo, 10, Font.BOLD, C_MUTED);
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(C_SURFACE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, C_BORDER),
                BorderFactory.createEmptyBorder(12, 13, 12, 13)));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.setMaximumSize(new Dimension(Integer.MAX_VALUE, content.getPreferredSize().height + 10));
        box.add(lbl);
        box.add(Box.createVerticalStrut(7));
        box.add(content);
        return box;
    }

    private JLabel label(String txt, int size, int style, Color color) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Segoe UI", style, size));
        l.setForeground(color);
        return l;
    }

    private JLabel statVal(String v) {
        JLabel l = label(v, 16, Font.BOLD, C_PRIMARY);
        return l;
    }

    private JPanel statBox(String titulo, JLabel val) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 1));
        p.setOpaque(false);
        p.add(val);
        p.add(label(titulo, 10, Font.PLAIN, C_MUTED));
        return p;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new AppArbol().setVisible(true));
    }
}