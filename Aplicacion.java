import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {

        System.out.println("Probando los métodos de la clase Algoritmos:");

        System.out.println("¿El número 2 es par?: " + Algoritmos.esPar(2));
        System.out.println("¿El número 9 es primo?: " + Algoritmos.esPrimo(9));

        String texto = "Java";
        System.out.println("Texto original: " + texto);
        System.out.println("Texto al revés: " + Algoritmos.stringEnReversa(texto));

        String frase = "Anita lava la tina";
        System.out.println("¿\"" + frase + "\" es palíndromo?: " + Algoritmos.esPalindromo(frase));

        System.out.println("\nSecuencia FizzBuzz hasta 15:");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
