
    public class main {

        public static void main(String[] args) {

            ArbolGeneral arbol = new ArbolGeneral("A");

            NodoGeneral B = new NodoGeneral("B");
            NodoGeneral C = new NodoGeneral("C");
            NodoGeneral D = new NodoGeneral("D");

            arbol.raiz.agregarHijo(B);
            arbol.raiz.agregarHijo(C);
            arbol.raiz.agregarHijo(D);

            B.agregarHijo(new NodoGeneral("E"));
            B.agregarHijo(new NodoGeneral("F"));

            C.agregarHijo(new NodoGeneral("G"));

            System.out.println("Recorrido Preorden:");
            arbol.preorden(arbol.raiz);
        }
    }
