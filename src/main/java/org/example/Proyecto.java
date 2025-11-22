class Proyecto extends Evaluacion {
    private int puntos;

    public Proyecto(String titulo, int puntos){
        super(titulo);
        this.puntos = puntos;
    }


    public String calificar(int aciertos){
        double nota = (aciertos * puntos) / 5.0;
        return " Proyecto " + getTitulo() + ": " + aciertos + " aciertos. Nota final: " + nota;
    }
}
