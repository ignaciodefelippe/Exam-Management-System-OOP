package aed;
import java.util.ArrayList;


public class Heap<T extends Comparable<T>> {
    

    private ArrayList<HandleHeap<T>> _array; 


    public static class HandleHeap<T> { 
        private T _valor; 
        private int _indice; 

        private HandleHeap(T valor, int indice) { 
            this._valor = valor;
            this._indice = indice; 
        }

        public T ObtenerValor() { 
            return _valor; 
        }
    }


    // Crea un heap vacío en O(1)
    public Heap() { 
        _array = new ArrayList<>(); 
    }


    // Crea un heap a partir de un array en O(n)
    public Heap(ArrayList<T> array, HandleHeap<T>[] handles) { 
        // O(1)
        this._array = new ArrayList<>(array.size());

        // O(n)
        for (int i = 0; i < array.size(); i++) {
            HandleHeap<T> handle = new HandleHeap<>(array.get(i), i);
            this._array.add(handle);
            handles[i] = handle;
        }

        for (int i = (_array.size() / 2) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }


    // Agrega un nuevo elemento en el heap en O(log n)
    public Heap.HandleHeap<T> Encolar(T objeto){
        // O(1)
        HandleHeap<T> handle = new HandleHeap<T>(objeto, _array.size()); 

        // O(1)
        _array.add(handle); 
        
        // O(log n)
        this.siftUp(_array.size()-1);
        
        // O(1)
        return handle; 
    }


    // Devuelve la cantidad de elementos en el heap en O(1)
    public int tamaño() { 
       return _array.size(); 
    }


    // Elimina y devuelve el primer elemento en O(log n)
    public T desencolar(){ 
        // Todo O(1)
        HandleHeap <T> handle = _array.get(0); 
        T res = handle.ObtenerValor(); 
        HandleHeap <T> ultimo = _array.get(_array.size() - 1); 
        _array.set(0, ultimo); 
        _array.remove(_array.size() - 1); 
        
        // O(log n)
        this.siftDown(0);

        // O(1)
        return res; 
    }


    // Reordenar el heap en O(log n)
    public void reordenar(HandleHeap<T> handle) { 
        // O(1)
        int i = handle._indice;

        if (i > 0 && _array.get(i)._valor.compareTo(_array.get(padre(i))._valor) < 0) { 
            // O(log n)
            siftUp(i); 
        } else {
            // O(log n)
            siftDown(i);
        }
    }


    // Todos O(1)
    private int padre(int i) { return (i - 1) / 2; }
    private int hijoIzq(int i) { return 2 * i + 1; } 
    private int hijoDer(int i) { return 2 * i + 2; }


    // Intercambia dos handles y actualiza sus índices internos en O(1)
    private void swap(int i, int j) { 
        HandleHeap<T> h1 = _array.get(i); 
        HandleHeap<T> h2 = _array.get(j);

        _array.set(i, h2); 
        _array.set(j, h1);

        h1._indice = j;
        h2._indice = i;
    }


    // Mueve un elemento hacia arriba en O(log n)
    private void siftUp(int i) {
        // O(log n)
        while (i > 0 && _array.get(i)._valor.compareTo(_array.get(padre(i))._valor) < 0) { 
            // O(1)
            swap(i, padre(i));
            // O(1)
            i = padre(i); 
        }
    }


    // Mueve un elemento hacia abajo en O(log n)
    private void siftDown(int i) {
        // O(1)
        int extremo = i; 
        int izq = hijoIzq(i);
        int der = hijoDer(i); 

        // O(1)
        if (izq < _array.size() && _array.get(izq)._valor.compareTo(_array.get(extremo)._valor) < 0) { 
            extremo = izq; 
        }
        // O(1)
        if (der < _array.size() && _array.get(der)._valor.compareTo(_array.get(extremo)._valor) < 0) { 
            extremo = der; 
        }

        // Usamos recursión que como máximo llega a O(log n) llamados
        if (extremo != i) {
            // O(1)
            swap(i, extremo); 
            // O(log n)
            siftDown(extremo);
        }
    }


}

