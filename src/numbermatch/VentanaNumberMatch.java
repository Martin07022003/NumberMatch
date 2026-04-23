package numbermatch;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class VentanaNumberMatch extends JFrame {
    private NumberMatch juego;
    private JButton[][] botones;
    private JLabel lblEncontradas;
    private JLabel lblPendientes;

    private int filaSeleccionada = -1;
    private int columnaSeleccionada = -1;

    public VentanaNumberMatch() {
        seleccionarTamano();
        inicializarVentana();
        actualizarVista();
    }

    private void seleccionarTamano() {
        int filas = pedirNumero("Número de filas (mínimo 4):", 4, 4);
        int columnas = pedirNumero("Número de columnas (mínimo 10):", 10, 10);
        juego = new NumberMatch(filas, columnas);
    }

    private int pedirNumero(String mensaje, int minimo, int valorDefault) {
        while (true) {
            String texto = JOptionPane.showInputDialog(this, mensaje, valorDefault);

            if (texto == null) {
                System.exit(0);
            }

            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo) {
                    return valor;
                }
                JOptionPane.showMessageDialog(this, "Debe ser mayor o igual a " + minimo);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
            }
        }
    }

    private void inicializarVentana() {
        setTitle("Number Match");
        setSize(1350, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel(new GridLayout(1, 2, 10, 10));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblEncontradas = new JLabel("Concordancias encontradas: 0");
        lblPendientes = new JLabel("Concordancias pendientes: 0");

        lblEncontradas.setFont(new Font("Arial", Font.BOLD, 18));
        lblPendientes.setFont(new Font("Arial", Font.BOLD, 18));

        panelSuperior.add(lblEncontradas);
        panelSuperior.add(lblPendientes);

        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelTablero = new JPanel(new GridLayout(juego.getFilas(), juego.getColumnas(), 8, 8));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        botones = new JButton[juego.getFilas()][juego.getColumnas()];

        for (int f = 0; f < juego.getFilas(); f++) {
            for (int c = 0; c < juego.getColumnas(); c++) {
                JButton boton = new JButton();
                boton.setFont(new Font("Arial", Font.BOLD, 22));

                final int fila = f;
                final int columna = c;

                boton.addActionListener(e -> manejarSeleccion(fila, columna));

                botones[f][c] = boton;
                panelTablero.add(boton);
            }
        }

        JScrollPane scroll = new JScrollPane(panelTablero);
        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

        JButton btnPista = new JButton("Pista");
        JButton btnDeshacer = new JButton("Deshacer");
        JButton btnReiniciar = new JButton("Reiniciar");

        btnPista.setFont(new Font("Arial", Font.BOLD, 16));
        btnDeshacer.setFont(new Font("Arial", Font.BOLD, 16));
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 16));

        btnPista.addActionListener(e -> mostrarPista());
        btnDeshacer.addActionListener(e -> deshacerMovimiento());
        btnReiniciar.addActionListener(e -> reiniciarJuego());

        panelInferior.add(btnPista);
        panelInferior.add(btnDeshacer);
        panelInferior.add(btnReiniciar);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void manejarSeleccion(int fila, int columna) {
        if (juego.estaVacia(fila, columna)) {
            return;
        }

        if (filaSeleccionada == -1 && columnaSeleccionada == -1) {
            filaSeleccionada = fila;
            columnaSeleccionada = columna;
            actualizarVista();
            return;
        }

        if (filaSeleccionada == fila && columnaSeleccionada == columna) {
            filaSeleccionada = -1;
            columnaSeleccionada = -1;
            actualizarVista();
            return;
        }

        boolean exito = juego.seleccionarPareja(filaSeleccionada, columnaSeleccionada, fila, columna);

        filaSeleccionada = -1;
        columnaSeleccionada = -1;
        actualizarVista();

        if (!exito) {
            JOptionPane.showMessageDialog(this, "Esas casillas no forman una concordancia válida.");
            return;
        }

        if (!juego.hayMovimientosDisponibles()) {
            JOptionPane.showMessageDialog(this, "Ya no hay más movimientos posibles. Fin del juego.");
        }
    }

    private void actualizarVista() {
        for (int f = 0; f < juego.getFilas(); f++) {
            for (int c = 0; c < juego.getColumnas(); c++) {
                Node n = juego.getNode(f, c);

                if (n == null || n.getNumber() == 0) {
                    botones[f][c].setText("");
                    botones[f][c].setEnabled(false);
                } else {
                    if (f == filaSeleccionada && c == columnaSeleccionada) {
                        botones[f][c].setText("[" + n.getNumber() + "]");
                    } else {
                        botones[f][c].setText(String.valueOf(n.getNumber()));
                    }
                    botones[f][c].setEnabled(true);
                }
            }
        }

        lblEncontradas.setText("Concordancias encontradas: " + juego.getConcordanciasEncontradas());
        lblPendientes.setText("Concordancias pendientes: " + juego.getConcordanciasPendientes());
    }

    private void mostrarPista() {
        Pista pista = juego.buscarPista();

        if (pista == null) {
            JOptionPane.showMessageDialog(this, "No hay pistas disponibles.");
            return;
        }

        Node n1 = juego.getNode(pista.getFila1(), pista.getColumna1());
        Node n2 = juego.getNode(pista.getFila2(), pista.getColumna2());

        JOptionPane.showMessageDialog(
                this,
                "Pista:\n"
                        + "(" + (pista.getFila1() + 1) + "," + (pista.getColumna1() + 1) + ") = " + n1.getNumber()
                        + "\n"
                        + "(" + (pista.getFila2() + 1) + "," + (pista.getColumna2() + 1) + ") = " + n2.getNumber()
        );
    }

    private void deshacerMovimiento() {
        boolean seDeshizo = juego.deshacer();

        if (!seDeshizo) {
            JOptionPane.showMessageDialog(this, "No hay movimientos para deshacer.");
            return;
        }

        filaSeleccionada = -1;
        columnaSeleccionada = -1;
        actualizarVista();
    }

    private void reiniciarJuego() {
        dispose();
        new VentanaNumberMatch().setVisible(true);
    }
}
