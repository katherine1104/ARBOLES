
import java.util.ArrayList;
import java.util.List;

    class NodoGeneral {

        String dato;
        List<NodoGeneral> hijos;

        public NodoGeneral(String dato) {
            this.dato = dato;
            this.hijos = new ArrayList<>();
        }

        public void agregarHijo(NodoGeneral hijo) {
            hijos.add(hijo);
        }
    }

