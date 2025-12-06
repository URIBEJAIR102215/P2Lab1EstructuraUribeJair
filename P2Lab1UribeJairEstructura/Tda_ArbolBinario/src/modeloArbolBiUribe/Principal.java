package modeloArbolBiUribe;

public class Principal {

    public static void mostrarRecorridos(Nodo raiz) {
        System.out.println("Recorrido Preorden:");
        RecorridoArbol.preorden(raiz);
        System.out.println();

        System.out.println("Recorrido Inorden:");
        RecorridoArbol.inorden(raiz);
        System.out.println();

        System.out.println("Recorrido Postorden:");
        RecorridoArbol.postorden(raiz);
        System.out.println();

        System.out.println("Número de nodos: " + RecorridoArbol.numNodos(raiz));
    }
}
