package tipoPilaUribe;

public class PilaLista {
	private NodoPila cima;

	public PilaLista() {
		cima = null;
	}

	public void pushPila(Object elemento) {
		NodoPila nuevo;
		nuevo = new NodoPila(elemento);
		nuevo.setSiguiente(cima);
		cima = nuevo;
	}

	public boolean pilaVacia() {
		return cima == null;
	}

	public Object popPila() throws Exception {
		if (pilaVacia())
			throw new Exception("Pila vacia, no se puede extraer");
		Object aux = cima.getElemento();
		cima = cima.getSiguiente();
		return aux;
	}
	
	public NodoPila cimaPila() {
		NodoPila aux = cima;
		if (!pilaVacia()) {
			aux=cima; 
		}
		return aux;
	}
	public void limpiarPila() {
		NodoPila t;
		while (!pilaVacia()) {
			t = cima;
			cima = cima.getSiguiente();
			t.siguiente = null;
		}
	}

}