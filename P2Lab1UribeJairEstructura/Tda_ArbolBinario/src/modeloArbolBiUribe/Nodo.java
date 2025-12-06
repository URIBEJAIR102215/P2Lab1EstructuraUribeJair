package modeloArbolBiUribe;

public class Nodo {
    protected Object dato;
    protected Nodo izdo;
    protected Nodo dcho;
    
    public Nodo(Object dato) {
        this.dato = dato;
        this.izdo = null;
        this.dcho = null;
    }

    public Nodo(Nodo izdo, Object dato, Nodo dcho) {
        this.dato = dato;
        this.izdo = izdo;
        this.dcho = dcho;
    }
    
    public Object getDato() {
        return dato;
    }
    
    public Nodo getIzdo() {
        return izdo;
    }
    
    public Nodo getDcho() {
        return dcho;
    }
    

    public void setDato(Object dato) {
        this.dato = dato;
    }
    
    public void subarbolIzdo(Nodo izdo) {
        this.izdo = izdo;
    }

    public void subarbolDcho(Nodo dcho) {
        this.dcho = dcho;
    }

    public void visitar() {
        System.out.print(dato + " ");
    }
    
    public Nodo subarbolIzdo() {
        return izdo;
    }
    
    public Nodo subarbolDcho() {
        return dcho;
    }
    
    public int numNodos() {
        return numNodos(this);
    }

    public static int numNodos(Nodo raiz) {
        if (raiz == null)
            return 0;
        else
            return 1 + numNodos(raiz.subarbolIzdo()) + 
                      numNodos(raiz.subarbolDcho());
    }
    
}