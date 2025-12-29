package aed;
import java.util.ArrayList;

public class Edr {

    private int[] _examenCanonico; 
    private int _ladoAula; 
    private Heap.HandleHeap[] _estudiantesPorId;
    private Heap<Estudiante> _estudiantesPorNota;
    private Heap<Estudiante> _entregaron; 


    // Inicializa el sistema EdR en O(E*R)
    public Edr(int LadoAula, int Cant_estudiantes, int[] ExamenCanonico) {
        // O(1)
        this._ladoAula = LadoAula;
        this._examenCanonico = ExamenCanonico;

        // O(1)
        this._entregaron = new Heap<>();

        // O(E)
        this._estudiantesPorId = new Heap.HandleHeap[Cant_estudiantes];
            

        // O(E)
        ArrayList<Estudiante> listaEstudiantes = new ArrayList<>(Cant_estudiantes);
        
        // El bucle se ejecuta E veces. O(E*R)
        for(int i = 0; i < Cant_estudiantes; i++){
            // O(R)
            Estudiante estudiante = new Estudiante(i, ExamenCanonico.length);
            // O(1)
            listaEstudiantes.add(estudiante);
        }

        // O(E)
        this._estudiantesPorNota = new Heap<>(listaEstudiantes, this._estudiantesPorId);
    }


//-------------------------------------------------NOTAS--------------------------------------------------------------------------


    // Devuelve las notas de todos los estudiantes en O(E)
    public double[] notas(){
        // O(E)
        double[] res = new double[_estudiantesPorId.length];

        // O(E)
        for(int i = 0; i < _estudiantesPorId.length; i++){ 
            // O(1)
            Estudiante e = (Estudiante) _estudiantesPorId[i].ObtenerValor();
            
            // O(1)
            res[i] = ((double) e.Correctas()/_examenCanonico.length)*100; 
        }

        // O(E)
        return res; 
    }


//------------------------------------------------COPIARSE------------------------------------------------------------------------


    // El estudiante se copia del vecino según las reglas en O(R + log E)
    public void copiarse(int estudiante) {
        // O(1)
        Estudiante estudianteObjeto = (Estudiante)_estudiantesPorId[estudiante].ObtenerValor(); 


        // Tiene como máximo 3 vecinos, esto es O(1)
        ArrayList<Integer> vecinos = new ArrayList<>(); 

        // O(1)
        Integer constante;
        if(_ladoAula % 2 != 0){
            constante = (_ladoAula + 1) / 2;
        }else{
            constante = _ladoAula / 2; 
        }

        // O(1)
        if(estudiante - constante >= 0){ 
            vecinos.add(estudiante - constante);
        }

        // estaEnMismaFila() es O(1).
        if(estaEnMismaFila(estudiante, estudiante - 1) && estudiante - 1 >= 0){ 
            vecinos.add(estudiante - 1);
        }
        if(estaEnMismaFila(estudiante, estudiante + 1) && estudiante + 1 < _estudiantesPorId.length){ 
            vecinos.add(estudiante + 1);
        }


        // O(1)
        Integer mejorVecinoId = 0;
        Integer maxRespuestasNuevas = 0; 

        // O(1)
        for(int i = 0; i < vecinos.size(); i++){
            // O(1)
            int idVecinoActual = vecinos.get(i); 
            Estudiante vecinoActual = (Estudiante)_estudiantesPorId[idVecinoActual].ObtenerValor(); 

            int respuestasNuevas = 0; 
            // O(R)
            for(int j = 0; j < _examenCanonico.length; j++){ 
                if(estudianteObjeto.ObtenerExamen()[j] == -1 && vecinoActual.ObtenerExamen()[j] != -1){ 
                    respuestasNuevas++;
                }
            }

            if (respuestasNuevas > maxRespuestasNuevas) {
                maxRespuestasNuevas = respuestasNuevas;
                mejorVecinoId = idVecinoActual;
            } else if (respuestasNuevas == maxRespuestasNuevas && respuestasNuevas > 0) {
                // Desempata por mayor id.
                if (mejorVecinoId == -1 || idVecinoActual > mejorVecinoId) {
                    mejorVecinoId = idVecinoActual;
                }
            }
        }


        // O(1)
        Integer i = 0;
        int[] examenEstudiante = estudianteObjeto.ObtenerExamen();
        Estudiante estudianteDeCopia = (Estudiante) _estudiantesPorId[mejorVecinoId].ObtenerValor(); 
        int[] examenDeCopia = estudianteDeCopia.ObtenerExamen(); 

        // O(R)
        while(i < _examenCanonico.length){ 
            if(examenEstudiante[i] == -1 && examenDeCopia[i] != -1){ 
                examenEstudiante[i] = examenDeCopia[i];
                if(_examenCanonico[i] == examenDeCopia[i]){ 
                    estudianteObjeto.CantidadCorrectas(estudianteObjeto.Correctas() + 1);
                }
                estudianteObjeto.CantidadCompletadas(estudianteObjeto.Completadas() + 1);
                break;
            }
            i++; 
        }

        // O(log E)
        _estudiantesPorNota.reordenar(_estudiantesPorId[estudiante]); 
    }


    // Chequea si dos id están en la misma fila en O(1)
    private boolean estaEnMismaFila(int e1, int e2){
        int resto; 
        int cantidadPorFila; 

        if(_ladoAula % 2 != 0){ 
            cantidadPorFila = (_ladoAula + 1) / 2; 
            resto = e1 % cantidadPorFila; 
        }else{ 
            cantidadPorFila = (_ladoAula / 2); 
            resto = e1 % cantidadPorFila; 
        }
        // Asumimos que los estudiantes son consecutivos
        
        if(resto == 0 && e2 < e1 || resto == cantidadPorFila - 1 && e1 < e2){ 
            return false;
        }else{
            return true;
        }
    }


 //-----------------------------------------------RESOLVER----------------------------------------------------------------


    // El estudiante resuelve un ejercicio en O(log E)
    public void resolver(int estudiante, int NroEjercicio, int res) {
        // O(1)
        Estudiante e = (Estudiante) _estudiantesPorId[estudiante].ObtenerValor(); 
        int[] examen = e.ObtenerExamen(); 
        examen[NroEjercicio] = res; 

        // O(1)
        if(_examenCanonico[NroEjercicio] == res){ 
            e.CantidadCorrectas(e.Correctas()+1);
        }

        // O(1)
        e.CantidadCompletadas(e.Completadas()+1);

        // O(log E)
        _estudiantesPorNota.reordenar(_estudiantesPorId[estudiante]); 
    }

    
//------------------------------------------------CONSULTAR DARK WEB-------------------------------------------------------


    // Los k estudiantes con peor puntaje copian el examenDW en O(k * (R + log E))
    public void consultarDarkWeb(int n, int[] examenDW) {
        // O(1)
        int cantCorrectas = 0; 
        ArrayList<Estudiante> kEstudiantes = new ArrayList<>(); 

        // O(R)
        for(int i=0; i<_examenCanonico.length; i++){
            if(_examenCanonico[i] == examenDW[i]){
                cantCorrectas += 1; 
            }
        }

        // O(k * (log E + R))
        for(int i = 0; i<n; i++){
            // O(log E) 
            Estudiante e = _estudiantesPorNota.desencolar(); 
            // O(1) 
            kEstudiantes.add(e); 
            // IgualarExamen copia el array elemento por elemento en O(R)
            e.IgualarExamen(examenDW); 

            e.CantidadCompletadas(examenDW.length); 
            e.CantidadCorrectas(cantCorrectas);
        }

        // O(k * log E)
        for(int i = 0; i<n; i++){ 
            // O(log E)
            _estudiantesPorNota.Encolar(kEstudiantes.get(i)); 
        }
    }


//-------------------------------------------------ENTREGAR-------------------------------------------------------------


    // El estudiante entrega su examen en O(log E)
    public void entregar(int estudiante) {
        // O(1)
        Estudiante e = (Estudiante) _estudiantesPorId[estudiante].ObtenerValor(); 

        // O(1)
        e.Entregar(); 

        // O(log E)
        _estudiantesPorNota.reordenar(_estudiantesPorId[estudiante]);

        // O(log E)
        _entregaron.Encolar(e);
    }


//-----------------------------------------------------CORREGIR---------------------------------------------------------


    // Devuelve las notas finales de los estudiantes que no se copiaron en O(E * log E)
    public NotaFinal[] corregir() {
        // O(1)
        ListaEnlazada<NotaFinal> estudiantes = new ListaEnlazada<>(); 

        // O(E * log E)
        while(_entregaron.tamaño() > 0){ 
            // O(log E)
            Estudiante e = _entregaron.desencolar();

            if(e.SeCopio() == false){ 
                // O(1)
                double nota = ((double)e.Correctas()/_examenCanonico.length)*100.0; 
                NotaFinal notaFinal = new NotaFinal(nota, e.Id()); 
                
                // Agregar adelante invierte el orden en O(1)
                estudiantes.agregarAdelante(notaFinal); 
            }
        }

        // O(E)
        NotaFinal[] res = new NotaFinal[estudiantes.longitud()]; 
        // O(1)
        ListaEnlazada<NotaFinal>.ListaIterador it = estudiantes.iterador(); 

        // O(E)
        int i = 0; 
        while(it.haySiguiente()){
            // O(1)
            res[i] = it.siguiente();
            i++;
        }

        // O(E)
        return res;
    }


//-------------------------------------------------------CHEQUEAR COPIAS-------------------------------------------------


    // Devuelve la lista de estudiantes sospechosos en O(E*R)
    public int[] chequearCopias() {
        // O(R)
        int[][] cantRespuestasPorPregunta = new int[_examenCanonico.length][10];                
        
        // O(E*R)
        for(int i = 0; i < _estudiantesPorId.length; i++){                                         
            // O(1)
            int[] examen = ((Estudiante)_estudiantesPorId[i].ObtenerValor()).ObtenerExamen();

            for(int j = 0; j < _examenCanonico.length; j++){
                if(examen[j] != -1){
                    // O(1)
                    cantRespuestasPorPregunta[j][examen[j]] += 1;
                }
            }
        }

        boolean[] estudiantes = new boolean[_estudiantesPorId.length];

        int copiones = 0;
        // O(E*R) 
        for(int i = 0; i < _estudiantesPorId.length; i++){
            // O(1) 
            Estudiante estudiante = (Estudiante)_estudiantesPorId[i].ObtenerValor();
            int[] examen = estudiante.ObtenerExamen();

            // Asumimos que es sospechoso hasta que una respuesta demuestre lo contrario
            boolean seCopio = true;

            // O(R)
            for(int j = 0; j < examen.length; j++){
                int respuesta = examen[j];
                
                if(respuesta != -1){ // en blanco no hay que considerarlas
                    // esMayorA25() es O(1)
                    // Se resta 1 para no contarse a sí mismo
                    if(esMayorA25((cantRespuestasPorPregunta[j][respuesta] - 1), _estudiantesPorId.length - 1) == false){
                        seCopio = false;
                        // Si una respuesta no cumple, se descarta en O(1)
                        break;
                    }
                }
            }

            // O(1)
            if(seCopio == true && estudiante.Completadas() > 0){
                // O(1)
                copiones += 1;
                estudiantes[i] = true;
                estudiante.Copiar(true);
            }
        }   

        // O(E)
        int[] res = new int[copiones];
        
        // O(1)
        int contadorRes = 0;
 
        // O(E)
        for(int i = 0; i < estudiantes.length; i++){
            if(estudiantes[i] == true){
                res[contadorRes] = i;
                contadorRes ++;
            }
        }
        
        // O(E)
        return res;
    }


    // Calcula el 25% en O(1)
    private boolean esMayorA25(int respuestas, int estudiantes){
        double porcentaje = (double) respuestas/estudiantes; 
        return porcentaje >= 0.25;
    }


}

