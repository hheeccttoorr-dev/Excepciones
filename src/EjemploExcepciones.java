import java.util.Scanner;

public class EjemploExcepciones {

    // Usa el dato como índice de un array de 5 posiciones
    public static void accederArray(String texto) {
        int[] numeros = {10, 20, 30, 40, 50};
        System.out.println("Probando con: " + texto);
        try {
            int indice = Integer.parseInt(texto);
            System.out.println("Acceso correcto al array: " + numeros[indice]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            // Un único catch para las dos excepciones (multi-catch)
            System.out.println("El dato no es válido.");
            if (e instanceof NumberFormatException) {
                System.out.println("Error de formato numérico.");
            } else {
                System.out.println("Índice fuera de los límites del array.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = "";
        boolean correcto = false;

        // Pide un número hasta que sea un entero
        while (!correcto) {
            System.out.print("Introduce un número entero: ");
            texto = sc.nextLine();
            try {
                int numero = Integer.parseInt(texto);
                System.out.println("Número introducido: " + numero);
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: eso no es un número entero.");
            } finally {
                System.out.println("Fin de la lectura");
            }
        }
        // Si hay dos errores antes de acertar, finally se ejecuta 3 veces (una por intento)

        // Primero con el número introducido y luego los casos del enunciado
        accederArray(texto);
        accederArray("abc");
        accederArray("7");
        accederArray("2");

        // Orden de los bloques catch (primero la específica)
        try {
            Integer.parseInt("hola");
        } catch (NumberFormatException e) {
            System.out.println("Capturada NumberFormatException");
        } catch (Exception e) {
            System.out.println("Capturada Exception");
        }

        /*
         Si se pone catch (Exception e) antes que catch (NumberFormatException e)
         no compila y sale el error:
         exception NumberFormatException has already been caught
         Las excepciones específicas van antes que las generales porque Exception
         ya atrapa también NumberFormatException, y el segundo catch nunca se ejecutaría.
         */

        sc.close();
    }
}
