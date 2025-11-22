class Evaluacion {
    private String titulo;

    public Evaluacion(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String calificar(int puntaje) {
        return "Resultado de la evaluación " + titulo + ": " + " aciertos.";

    }
}