/**
 * Taller Práctico - Unidad 1
 * Tema: Arrays y Programación Estructurada
 *
 * Este programa gestiona un conjunto de números enteros almacenados en un array.
 * Proporciona métodos para mostrar los valores, calcular la suma, el promedio
 * y encontrar el valor mayor, aplicando principios de programación estructurada.
 */
public class arrays {

    public static void main(String[] args) {
        // Definimos un array de enteros con al menos 8 valores (cumple 3.1)
        int[] datos = {15, 8, 23, 5, 42, 16, 4, 31};

        // Mostrar todos los valores
        System.out.println("=== Valores del array ===");
        mostrarValores(datos);

        // Calcular y mostrar la suma
        int suma = calcularSuma(datos);
        System.out.println("\nSuma total: " + suma);

        // Calcular y mostrar el promedio
        double promedio = calcularPromedio(datos);
        System.out.println("Promedio: " + promedio);

        // Identificar y mostrar el valor mayor
        int mayor = obtenerMayor(datos);
        System.out.println("Valor mayor: " + mayor);
    }

    /**
     * Muestra todos los valores almacenados en el array.
     * @param datos Array de enteros a mostrar.
     */
    public static void mostrarValores(int[] datos) {
        // Uso de ciclo for para recorrer el array
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println(); // Salto de línea final
    }

    /**
     * Calcula y retorna la suma total de los valores del array.
     * @param datos Array de enteros.
     * @return Suma de todos los elementos.
     */
    public static int calcularSuma(int[] datos) {
        int suma = 0;
        for (int i = 0; i < datos.length; i++) {
            suma += datos[i];
        }
        return suma;
    }

    /**
     * Calcula y retorna el promedio de los valores del array.
     * Se utiliza una estructura de selección (if) para evitar división por cero
     * en caso de que el array esté vacío (aunque el problema garantiza al menos 8 valores).
     * @param datos Array de enteros.
     * @return Promedio como double.
     */
    public static double calcularPromedio(int[] datos) {
        int suma = calcularSuma(datos); // Reutilizamos el método de suma
        if (datos.length > 0) {
            return (double) suma / datos.length;
        } else {
            return 0; // Caso de array vacío, no ocurrirá aquí
        }
    }

    /**
     * Identifica y retorna el valor mayor almacenado en el array.
     * @param datos Array de enteros.
     * @return El valor máximo encontrado.
     */
    public static int obtenerMayor(int[] datos) {
        // Suponemos que el array tiene al menos un elemento (por enunciado)
        int mayor = datos[0];
        for (int i = 1; i < datos.length; i++) {
            // Uso de if para comparar
            if (datos[i] > mayor) {
                mayor = datos[i];
            }
        }
        return mayor;
    }
}