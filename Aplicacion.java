import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {

        System.out.println("¿ 2 es un numero par?: " + Algoritmos.esPar(2));
        System.out.println("¿ 23 es un numero primo?:" + Algoritmos.esPrimo(7));
        System.out.println("Reversa de un 'hola':" + Algoritmos.stringEnReversa("hola"));
        System.out.println("¿'ojo es palindromo?:  " + Algoritmos.esPalindromo("ojo"));
        System.out.println("\n FizzBuzz hasta 15: ");
        Algoritmos.secuenciaFizzBuzz(15);
    }

}
