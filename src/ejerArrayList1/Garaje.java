package ejerArrayList1;

import java.util.ArrayList;

public class Garaje <T>{
	private ArrayList<T> lista;
	
	
	public Garaje() {
		this.lista = lista;
	}
	void añadir(T elemento) {
		lista.add(elemento);
	}
	void eliminar(T elemento) {
		lista.remove(elemento);
	}
	public T obtener(int indice) {
		return lista.get(indice);
	}
	public int tamaño() {
		return lista.size();
	}
	public boolean contiene(T elemento) {
		return lista.contains(elemento);
	}
}
