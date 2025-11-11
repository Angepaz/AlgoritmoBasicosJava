package clases;

public class Algoritmos {

    // Para saber si un número es par
    public static boolean esPar(int numero) {
        if (numero % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // Para saber si un número es primo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Método para escribir un texto invertido
    public static String stringEnReversa(String texto) {
        String reverso = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            reverso = reverso + texto.charAt(i);
        }

        return reverso;
    }

    // Paara saber si una frase es palíndromo
    public static boolean esPalindromo(String texto) {
        String original = texto.replace(" ", "").toLowerCase();
        String reverso = stringEnReversa(original);

        if (original.equals(reverso)) {
            return true;
        } else {
            return false;
        }
    }

    // imprime FizzBuzz de acuerdo si un numero es multiplo de 3 o 5, o ambos
    public static void secuenciaFizzBuzz(int numero) {
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
