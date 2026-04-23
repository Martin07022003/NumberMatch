package numbermatch;

public class ListaSimple {
    private NodoLista inicio;

    private class NodoLista {
        private Node info;
        private NodoLista sig;

        public NodoLista(Node info) {
            this.info = info;
            this.sig = null;
        }
    }

    public ListaSimple() {
        this.inicio = null;
    }

    public void insertaInicio(Node dato) {
        NodoLista nuevo = new NodoLista(dato);
        nuevo.sig = inicio;
        inicio = nuevo;
    }

    public Node eliminaInicio() {
        if (inicio == null) return null;

        Node dato = inicio.info;
        inicio = inicio.sig;
        return dato;
    }

    public void insertaFinal(Node dato) {
        NodoLista nuevo = new NodoLista(dato);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoLista temp = inicio;
            while (temp.sig != null) {
                temp = temp.sig;
            }
            temp.sig = nuevo;
        }
    }

    public Node eliminaFinal() {
        if (inicio == null) return null;

        if (inicio.sig == null) {
            Node dato = inicio.info;
            inicio = null;
            return dato;
        }

        NodoLista temp = inicio;
        while (temp.sig.sig != null) {
            temp = temp.sig;
        }

        Node dato = temp.sig.info;
        temp.sig = null;
        return dato;
    }

    public Node obtener(int indice) {
        if (indice < 0) return null;

        NodoLista temp = inicio;
        int i = 0;

        while (temp != null) {
            if (i == indice) {
                return temp.info;
            }
            temp = temp.sig;
            i++;
        }

        return null;
    }

    public int tamano() {
        int contador = 0;
        NodoLista temp = inicio;

        while (temp != null) {
            contador++;
            temp = temp.sig;
        }

        return contador;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public String mostrarLista() {
        if (inicio == null) return "La lista está vacía";

        String resultado = "";
        NodoLista temp = inicio;

        while (temp != null) {
            resultado += "[" + temp.info + "] -> ";
            temp = temp.sig;
        }

        return resultado + "null";
    }
}
