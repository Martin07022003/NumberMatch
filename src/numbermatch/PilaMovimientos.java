package numbermatch;

public class PilaMovimientos {
    private NodoPila cima;

    private static class NodoPila {
        private Movimiento movimiento;
        private NodoPila siguiente;

        public NodoPila(Movimiento movimiento) {
            this.movimiento = movimiento;
            this.siguiente = null;
        }
    }

    public PilaMovimientos() {
        cima = null;
    }

    public void push(Movimiento movimiento) {
        NodoPila nuevo = new NodoPila(movimiento);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public Movimiento pop() {
        if (cima == null) {
            return null;
        }

        Movimiento movimiento = cima.movimiento;
        cima = cima.siguiente;
        return movimiento;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}
