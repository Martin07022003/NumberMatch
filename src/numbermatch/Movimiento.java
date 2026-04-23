package numbermatch;

public class Movimiento {
    private int fila1;
    private int columna1;
    private int fila2;
    private int columna2;
    private int numero1;
    private int numero2;

    public Movimiento(int fila1, int columna1, int fila2, int columna2, int numero1, int numero2) {
        this.fila1 = fila1;
        this.columna1 = columna1;
        this.fila2 = fila2;
        this.columna2 = columna2;
        this.numero1 = numero1;
        this.numero2 = numero2;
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

    public int getNumero1() {
        return numero1;
    }

    public int getNumero2() {
        return numero2;
    }
}
