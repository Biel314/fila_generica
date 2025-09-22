package dev.gsgs;

public class fila <T>{

	node<T> inicio;
	node<T> fim;
	
	public fila() {
		inicio = null;
		fim = null;
	}
	
	public boolean isEmpty() {
		if(inicio == null && fim == null) {
			return true;
		} else {
			return false;
		}
	}

	public void insert(T valor) {
		node<T> elemento = new node<>();
		
		elemento.data = valor;
		elemento.next = null;
		
		if(isEmpty()) {
			fim = elemento;
			inicio = elemento;
		} else {
			fim.next = elemento;
			fim = elemento;
		}
	}
	
	public T remove() throws Exception {
		if(isEmpty()) {
			throw new Exception("Fila vazia");
		}
		
		T valor = inicio.data;
		
		if(inicio == fim && inicio != null) {
			inicio = null;
			fim = null;
		} else {
			inicio = inicio.next;
		}
		
		return valor;
	}
	
	public int size() {
		int cont = 0;
		
		if(!isEmpty()) {
			node<T> auxiliar = inicio;
			
			while(auxiliar != null) {
				cont++;
				auxiliar = auxiliar.next;
			}
		}
		
		return cont;
	}
	
	public void list() throws Exception {
		if(isEmpty()) {
			throw new Exception("Fila vazia");
		}
		
		node<T> auxiliar = inicio;
		while(auxiliar != null) {
			//               auxiliar.toString()
			System.out.print(auxiliar.data + " ");
			auxiliar = auxiliar.next;
		}
		System.out.println("");
	}
}
