package modeloArbolBiUribe;

public class ArbolBinario {
    protected Nodo raiz;
    
    public ArbolBinario() {
        this.raiz = null;
    }

    public ArbolBinario(Nodo raiz) {
        this.raiz = raiz;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    } 
    
    public boolean esVacio () {
        return raiz == null;
        
    }
    
    public static Nodo nuevoArbol (Nodo ramaIzdo, Object dato, Nodo ramaDcho) {
        return new Nodo (ramaIzdo, dato,ramaDcho );
        
    }  
    
}