package modeloArbolBiUribe;

import tipoPilaUribe.PilaLista;

public class Expresion {

    public static Nodo crearArbolExpresion(String expresion) throws Exception {
        PilaLista pila = new PilaLista();

        for (char c : expresion.toCharArray()) {

            if (Character.isLetterOrDigit(c)) {
                pila.pushPila(ArbolBinario.nuevoArbol(null, c, null));
            }
            else {
                Nodo der = (Nodo) pila.popPila();
                Nodo izq = (Nodo) pila.popPila();
                pila.pushPila(ArbolBinario.nuevoArbol(izq, c, der));
            }
        }

        return (Nodo) pila.popPila();
    }
}
