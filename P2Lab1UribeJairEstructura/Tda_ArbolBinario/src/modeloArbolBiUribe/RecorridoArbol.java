package modeloArbolBiUribe;

import modeloArbolBiUribe.Nodo;

public class RecorridoArbol {
    public static void preorden(Nodo r) {
        if (r != null) {
            r.visitar();
            preorden(r.subarbolIzdo());
            preorden(r.subarbolDcho());
        }
    }

    public static void inorden(Nodo r) {
        if (r != null) {
            inorden(r.subarbolIzdo());
            r.visitar();
            inorden(r.subarbolDcho());
        }
    }

    public static void postorden(Nodo r) {
        if (r != null) {
            postorden(r.subarbolIzdo());
            postorden(r.subarbolDcho());
            r.visitar();
        }
    }

    public static int numNodos(Nodo raiz) {
        if (raiz == null)
            return 0;
        else
            return 1 + numNodos(raiz.subarbolIzdo()) +
                       numNodos(raiz.subarbolDcho());
    }

    public static String preordenString(Nodo r) {
        if (r == null) return "";
        return r.getDato().toString() + " " +
               preordenString(r.subarbolIzdo()) +
               preordenString(r.subarbolDcho());
    }

    public static String inordenString(Nodo r) {
        if (r == null) return "";
        return inordenString(r.subarbolIzdo()) +
               r.getDato().toString() + " " +
               inordenString(r.subarbolDcho());
    }

    public static String postordenString(Nodo r) {
        if (r == null) return "";
        return postordenString(r.subarbolIzdo()) +
               postordenString(r.subarbolDcho()) +
               r.getDato().toString() + " ";
    }
}
