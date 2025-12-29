package aed;

public class ListaEnlazada<T>{
    private Nodo primero;
    private Nodo ultimo;

    private class Nodo {
        T valor;
        Nodo sig;
        Nodo ant;

        Nodo(T v) {valor = v;}
    }

    public ListaEnlazada() {
        primero = null;
        ultimo = null;
    }

    public int longitud() {
        int contador = 0;
        if(primero != null){
            contador = 1;
            Nodo nodo = primero;
            while(nodo.sig != null){
                nodo = nodo.sig;
                contador++;
            }
        }
        return contador;
    }

    public void agregarAdelante(T elem) {
        Nodo nuevo = new Nodo(elem);
        if(primero != null){
            nuevo.sig = primero;
            primero.ant = nuevo;
        }else{
            ultimo = nuevo;
        }
        primero = nuevo;
    }

    public void agregarAtras(T elem) {
        Nodo nuevo = new Nodo(elem);
        if(ultimo != null){
            ultimo.sig = nuevo;
            nuevo.ant = ultimo;
        }else{
            primero = nuevo;
        }
        ultimo = nuevo;
    }

    public T obtener(int i) {
        int j = 0;
        Nodo nodo = primero;
        while(j<i){
            nodo = nodo.sig;
            j++;
        }
        return nodo.valor;
    }

    public void eliminar(int i) {
        int j = 0;
        Nodo nodo = primero;
        while(j<i){
            nodo = nodo.sig;
            j++;
        }
        if(nodo.ant != null && nodo.sig != null){
            nodo.ant.sig = nodo.sig;
            nodo.sig.ant = nodo.ant;
        }else if(nodo.ant == null && nodo.sig == null){
            primero = null;
            ultimo = null;
        }else if (nodo.ant == null) {
            primero = nodo.sig;
            primero.ant = null;
        }else{
            ultimo = nodo.ant;
            ultimo.sig = null;
        }
        
    }

    public void modificarPosicion(int indice, T elem) {
        int j = 0;
        Nodo nodo = primero;
        while(j<indice){
            nodo = nodo.sig;
            j++;
        }
        nodo.valor = elem;
    }

    public ListaEnlazada(ListaEnlazada<T> lista) {
        for(int i = 0; i<lista.longitud(); i++){
            this.agregarAtras(lista.obtener(i));
        }
    }
    
    @Override
    public String toString() {
        String lista = "[";
        for(int i = 0; i<this.longitud()-1; i++){
            lista +=this.obtener(i)+", ";
        }
        if(ultimo != null){
            lista += ultimo.valor+"]";
        }
        return lista;
    }

    public class ListaIterador{
    	Nodo nodo;
        public ListaIterador(){
            nodo = new Nodo(null);
            nodo.sig = primero;
        }

        public boolean haySiguiente() {
	        return nodo.sig != null;
        }
        
        public boolean hayAnterior() {
	        return nodo.ant != null;
        }

        public T siguiente() {
            nodo.ant = nodo.sig;
            T valor = nodo.sig.valor;
	        nodo.sig = nodo.sig.sig;
            return valor;
        }
        

        public T anterior() {
	        nodo.sig = nodo.ant;
            T valor = nodo.ant.valor;
	        nodo.ant = nodo.ant.ant;
            return valor;
        }
    }

    public ListaIterador iterador() {
	    return new ListaIterador();
    }

}
