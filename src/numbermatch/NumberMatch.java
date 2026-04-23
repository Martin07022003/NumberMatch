package numbermatch;

import java.util.Random;

public class NumberMatch {
    private ListaSimple lista;
    private int filas;
    private int columnas;
    private int encontradas;
    private PilaMovimientos historial;

    private static final int ARRIBA = 0, ABAJO = 1, IZQUIERDA = 2, DERECHA = 3;
    private static final int ARRIBA_IZQUIERDA = 4, ARRIBA_DERECHA = 5,
            ABAJO_IZQUIERDA = 6, ABAJO_DERECHA = 7;

    public NumberMatch(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.encontradas = 0;
        this.historial = new PilaMovimientos();

        inicializarTablero();
        conectarNodos();
    }

    private void inicializarTablero() {
        lista = new ListaSimple();
        Random random = new Random();

        for (int i = 0; i < filas * columnas; i++) {
            int numero = random.nextInt(9) + 1;
            Node nuevo = new Node(numero);
            lista.insertaFinal(nuevo);
        }
    }

    private void conectarNodos() {
        int total = filas * columnas;
        for (int i = 0; i < total; i++) {
            Node actual = lista.obtener(i);
            int f = i / columnas;
            int c = i % columnas;

            // A,B,D,I
            if (f > 0) actual.setUp(lista.obtener(i - columnas));
            if (f < filas - 1) actual.setDown(lista.obtener(i + columnas));

            if (i > 0) actual.setLeft(lista.obtener(i - 1));
            if (i < total - 1) actual.setRight(lista.obtener(i + 1));

            // Diagonal
            if (f > 0 && c > 0) actual.setUpLeft(lista.obtener(i - columnas - 1));
            if (f > 0 && c < columnas - 1) actual.setUpRight(lista.obtener(i - columnas + 1));
            if (f < filas - 1 && c > 0) actual.setDownLeft(lista.obtener(i + columnas - 1));
            if (f < filas - 1 && c < columnas - 1) actual.setDownRight(lista.obtener(i + columnas + 1));
        }
    }

    public Node getNode(int fila, int columna) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return null;
        }
        int indice = (fila * columnas) + columna;
        return lista.obtener(indice);
    }

    public boolean seleccionarPareja(int fila1, int columna1, int fila2, int columna2) {
        if (fila1 == fila2 && columna1 == columna2) return false;

        Node n1 = getNode(fila1, columna1);
        Node n2 = getNode(fila2, columna2);

        if (n1 == null || n2 == null || n1.getNumber() == 0 || n2.getNumber() == 0) {
            return false;
        }

        if (!sePuedeEmparejar(n1, n2)) return false;

        historial.push(new Movimiento(fila1, columna1, fila2, columna2, n1.getNumber(), n2.getNumber()));

        n1.setNumber(0);
        n2.setNumber(0);
        encontradas++;

        return true;
    }

    public boolean estaVacia(int fila, int columna) {
        Node n = getNode(fila, columna);
        return n == null || n.getNumber() == 0;
    }

    public boolean deshacer() {
        Movimiento mov = historial.pop();
        if (mov == null) return false;

        Node n1 = getNode(mov.getFila1(), mov.getColumna1());
        Node n2 = getNode(mov.getFila2(), mov.getColumna2());

        if (n1 != null) n1.setNumber(mov.getNumero1());
        if (n2 != null) n2.setNumber(mov.getNumero2());

        if (encontradas > 0) encontradas--;
        return true;
    }

    public Pista buscarPista() {
        int total = lista.tamano();
        for (int i = 0; i < total; i++) {
            Node n1 = lista.obtener(i);
            if (n1 == null || n1.getNumber() == 0) continue;

            for (int j = i + 1; j < total; j++) {
                Node n2 = lista.obtener(j);
                if (n2 != null && sePuedeEmparejar(n1, n2)) {
                    return new Pista(i / columnas, i % columnas, j / columnas, j % columnas);
                }
            }
        }
        return null;
    }

    public boolean hayMovimientosDisponibles() {
        return buscarPista() != null;
    }

    public int getConcordanciasPendientes() {
        int pendientes = 0;
        int total = lista.tamano();
        for (int i = 0; i < total; i++) {
            Node n1 = lista.obtener(i);
            if (n1 == null || n1.getNumber() == 0) continue;
            for (int j = i + 1; j < total; j++) {
                Node n2 = lista.obtener(j);
                if (n2 != null && sePuedeEmparejar(n1, n2)) pendientes++;
            }
        }
        return pendientes;
    }

    private boolean sePuedeEmparejar(Node n1, Node n2) {
        return n1.isMatchValue(n2) && existeCaminoRecto(n1, n2);
    }

    private boolean existeCaminoRecto(Node origen, Node destino) {
        for (int d = 0; d < 8; d++) {
            if (caminoEnDireccion(origen, destino, d)) return true;
        }
        return false;
    }

    private boolean caminoEnDireccion(Node origen, Node destino, int direccion) {
        Node actual = siguienteEnDireccion(origen, direccion);
        while (actual != null) {
            if (actual == destino) return true;
            if (actual.getNumber() != 0) return false;
            actual = siguienteEnDireccion(actual, direccion);
        }
        return false;
    }

    private Node siguienteEnDireccion(Node n, int direccion) {
        switch (direccion) {
            case ARRIBA: return n.getUp();
            case ABAJO: return n.getDown();
            case IZQUIERDA: return n.getLeft();
            case DERECHA: return n.getRight();
            case ARRIBA_IZQUIERDA: return n.getUpLeft();
            case ARRIBA_DERECHA: return n.getUpRight();
            case ABAJO_IZQUIERDA: return n.getDownLeft();
            case ABAJO_DERECHA: return n.getDownRight();
            default: return null;
        }
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public int getConcordanciasEncontradas() { return encontradas; }
}