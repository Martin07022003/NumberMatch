package numbermatch;

public class Pista {
    private int fila1;
    private int columna1;
    private int fila2;
    private int columna2;

    public Pista(int fila1, int columna1, int fila2, int columna2) {
        this.fila1 = fila1;
        this.columna1 = columna1;
        this.fila2 = fila2;
        this.columna2 = columna2;
    }

    public int getFila1() {
        return fila1;
    }

    public int getColumna1() {
        return columna1;
    }

    public int getFila2() {
        return fila2;
    }

    public int getColumna2() {
        return columna2;
    }
}