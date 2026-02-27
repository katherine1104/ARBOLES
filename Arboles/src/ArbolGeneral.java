class ArbolGeneral {

    NodoGeneral raiz;

    public ArbolGeneral(String datoRaiz) {
        raiz = new NodoGeneral(datoRaiz);
    }

    // Recorrido Preorden
    public void preorden(NodoGeneral nodo) {
        if (nodo == null) return;

        System.out.print(nodo.dato + " ");

        for (NodoGeneral hijo : nodo.hijos) {
            preorden(hijo);
        }
    }
}

