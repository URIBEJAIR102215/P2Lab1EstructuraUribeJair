package modeloArbolBiUribe;

import tipoPilaUribe.PilaLista;

public class Genealogica {

    public static Nodo crearArbolGenealogico() throws Exception {

        Nodo a1, a2, a;
        PilaLista pila = new PilaLista();

        a1 = ArbolBinario.nuevoArbol(null, "Anyora", null);
        a2 = ArbolBinario.nuevoArbol(null, "Abel", null);
        a = ArbolBinario.nuevoArbol(a1, "M Jesus", a2);
        pila.pushPila(a);

        a1 = ArbolBinario.nuevoArbol(null, "Maria", null);
        a2 = ArbolBinario.nuevoArbol(null, "Rodrigo", null);
        a = ArbolBinario.nuevoArbol(a1, "Esperanza", a2);
        pila.pushPila(a);

        a2 = (Nodo) pila.popPila();
        a1 = (Nodo) pila.popPila();

        return ArbolBinario.nuevoArbol(a1, "Esperanza", a2);
    }
}