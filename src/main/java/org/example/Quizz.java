class Quizz extends Evaluacion {
    private int puntos;

    public Quizz(String titulo, int puntos) {
        super(titulo);
        this.puntos = puntos;
    }

public String calificar(int aciertos) {
    double nota = (aciertos * puntos) / 10.0;
    return "Quizz " + getTitulo() + ": obtuviste " + aciertos + " aciertos. Nota final: " + nota;
}
}
