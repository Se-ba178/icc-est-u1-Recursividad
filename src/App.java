public class App {
    public static void main(String[] args) throws Exception {
        Ejercicios ejercicio = new Ejercicios();
        System.out.println("Ejercicio 1 ");
        int resultadoUno = ejercicio.sumaConsecutivos(5);
        System.out.println(resultadoUno);

        System.out.println("------------------");
        int resultadoDos = ejercicio.sumaConsecutivosPasos(5);
        System.out.println(resultadoDos);

        System.out.println("------------------");
        System.out.println("Ejercicio 3 ");
        int restDos = ejercicio.getPotencia(2, 5);
        System.out.println(restDos);

        System.out.println("------------------");
        System.out.println("Ejercicio 4 ");
        int restTres = ejercicio.sumaDigitos(456);
        System.out.println(restTres);

    
    }
}
