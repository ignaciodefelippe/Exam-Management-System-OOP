package aed;

public class NotaFinal implements Comparable<NotaFinal> {


    public double _nota;
    public int _id;


    public NotaFinal(double nota, int id){
        _nota = nota;
        _id = id;
    }


    public int compareTo(NotaFinal otra){
        if (otra._id != this._id){
            return this._id - otra._id;
        }
        return Double.compare(this._nota, otra._nota);
    }

    // Lo necesitamos para poder comparar los objetos de tipo NotaFinal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        NotaFinal notaFinal = (NotaFinal) obj;
        return Double.compare(notaFinal._nota, _nota) == 0 && _id == notaFinal._id;
    }
    

}

