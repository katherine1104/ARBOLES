class ArbolBinario {

    NodoBinario raiz;

    public void insertar(int dato) {
        raiz = insertarRec(raiz, dato);
    }

    private NodoBinario insertarRec(NodoBinario raiz, int dato) {

        if (raiz == null) {
            raiz = new NodoBinario(dato);
            return raiz;
        }

        if (dato < raiz.dato)
            raiz.izquierdo = insertarRec(raiz.izquierdo, dato);
        else
            raiz.derecho = insertarRec(raiz.derecho, dato);

        return raiz;
    }

    // Inorden
    public void inorden(NodoBinario nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecho);
        }
    }
}