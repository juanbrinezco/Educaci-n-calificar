public class Main {
    public static void main(String[] args) {
        Evaluacion eval1 = new Quizz("Matemáticas", 10);
        Evaluacion eval2 = new Proyecto("Robótica", 20);


        System.out.println(eval1.calificar(8));
        System.out.println(eval2.calificar(4));
    }
}        