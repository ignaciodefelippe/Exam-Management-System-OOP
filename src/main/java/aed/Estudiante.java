package aed;


public class Estudiante implements Comparable<Estudiante>{


    private int id;
    private int[] examen;
    private int cantidadCorrectas;
    private int cantidadCompletadas;
    private boolean entrego;
    private boolean seCopio;


    // Asignaciones en O(1) y examen en O(R)
    public Estudiante(int id, int R) {
        this.id = id;
        this.cantidadCorrectas = 0;
        this.cantidadCompletadas = 0;
        this.entrego = false;
        this.seCopio = false;

        this.examen = new int[R];
        for (int i = 0; i < this.examen.length; i++) {
            this.examen[i] = -1;
        }
    }


    // O(1)
    public int Id() { 
        return id; 
    }


    // O(1)
    public int[] ObtenerExamen() { 
        return examen; 
    }


    // O(R)
    public void IgualarExamen(int[] examenACopiar) { 
        for(int i = 0; i<examenACopiar.length; i++){
            int respuesta = examenACopiar[i];
            examen[i] = respuesta;
        } 
    }


    // O(1)
    public int Correctas() { 
        return cantidadCorrectas; 
    }


    // O(1)
    public void CantidadCorrectas(int c) { 
        this.cantidadCorrectas = c; 
    }

    
    // O(1)
    public int Completadas() { 
        return cantidadCompletadas; 
    }


    // O(1)
    public void CantidadCompletadas(int c) { 
        this.cantidadCompletadas = c; 
    }


    // O(1)
    public boolean YaEntrego() { 
        return entrego; 
    }


    // O(1)
    public void Entregar() { 
        this.entrego = true; 
    }


    // O(1)
    public boolean SeCopio() { 
        return seCopio; 
    }


    // O(1)
    public void Copiar(boolean s) { 
        this.seCopio = s; 
    }


    // Verifica principalmente si entregó, luego por menor nota y desemapa por mayor Id al final
    public int compareTo(Estudiante otro){
        // Compara si entregó o no
        if(this.entrego != otro.entrego){
            if(this.entrego == true){
                return 1;
            }else{
                return -1;
            }
        }

        // Compara por menor nota
        if (otro.cantidadCorrectas != this.cantidadCorrectas){
            return this.cantidadCorrectas - otro.cantidadCorrectas;
        }

        // Compara por mayor Id
        return Double.compare(this.id, otro.id);
    }


}

