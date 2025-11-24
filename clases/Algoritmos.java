package  clases;
public class Algoritmos {//aquí entendí que sólo es estático, por eso vamos con public static
    public static boolean esPar(int num) {//esto es para los números pares
        return num % 2 == 0;
    }
    public static boolean esPrimo(int num) {//esto es para los números primos aquellos divisibles por 1 y ellos mismos
        if (num <= 1) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static String stringEnReversa(String texto) {//este es el método que retorna el String, escrito de atrás para adelante
        String reversa = "";
        for (int i = texto.length() - 1; i>= 0; i--) {
            reversa += texto.charAt(i);
        }
        return reversa;
    }
    public  static boolean esPalindromo(String texto) {//y este es el método que trabaja como booleano, dice si es falso o verdadero si la palabra es palindromo 
        String reversa = stringEnReversa(texto);
        return texto.equalsIgnoreCase(reversa);
    }
///////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*REQUERIMIENTOS DEL MÉTODO secuenciaFizzBuzz:

    Crea el método estático secuenciaFizzBuzz el cual recibe como parámetro un número entero. 
    Este método se encarga de imprimir en terminal la secuencia FizzBuzz la cual se genera de la siguiente
     forma:
Imprime en terminal del número 1 hasta el número dado como parámetro.
Reemplazar cada número divisible por 3 por la palabra Fizz.
Reemplazar cada número divisible por 5 por la palabra Buzz.
Reemplazar cada número divisible por ambos 3 y 5 por FizzBuzz Ejemplo: secuenciaFizzBuzz(15) 
    
*/
    public static void secuenciaFizzBuzz(int limite){
        for (int i = 1;  i <= limite; i++) {
            if (i % 15 == 0 ) System.out.println("FizzBuzz");
            else if (i % 3 == 0) System.out.println("Fizz");
            else if (i % 5 == 0) System.out.println("Buzz");
            else System.out.print(i + " ");
        }
    }
}