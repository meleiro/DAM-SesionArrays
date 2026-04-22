// Importación de una clase de la librería SQL.
// En este programa NO se está usando, así que realmente se podría eliminar.
// Si no se usa, sobra.
import java.sql.SQLOutput;

// Definición de la clase principal del programa.
// En Java, todo el código debe estar dentro de una clase.
public class Main {

    // Método principal: es el punto de entrada del programa.
    // Cuando ejecutas el programa, Java empieza por aquí.
    public static void main(String[] args) {

        // Variable entera que guarda el número de profesores reales cargados.
        // Aunque el array de profesores tiene tamaño 10, solo vamos a usar 4 posiciones.
        int numProfesores = 4;


        // Declaración de un array de String llamado profesores.
        // Aquí solo se declara la variable, todavía no se crea el array.
        String[] profesores;

        // Inicialización del array.
        // Se crea un array de 10 posiciones para almacenar nombres de profesores.
        // Al ser un array de String, todas las posiciones empiezan valiendo null.
        profesores = new String[10];

        // Declaración de otro array de String.
        String[] asignaturas;

        // Inicialización directa del array asignaturas.
        // Aquí se crea el array y se le asignan ya sus valores iniciales.
        // Tiene 3 elementos: "Pro", "LM" y "BBDD".
        asignaturas = new String[]{"Pro", "LM", "BBDD"};

        // Declaración e inicialización de una matriz de tipo double.
        // Tiene 5 filas y 4 columnas.
        // Todos sus valores comienzan en 0.0 por defecto.
        double matriz[][] = new double[5][4];



        // Declaración e inicialización directa de un array de alumnos.
        // Este array tiene 4 elementos.
        String[] alumnos = {"Jacinto", "Ladislao", "Edelmira", "Rigoberta"};

        // Asignación manual de valores a las posiciones del array profesores.
        // Como el array ya fue creado con tamaño 10, ahora rellenamos algunas posiciones.
        profesores[0] = "Ana";
        profesores[1] = "Pepita";
        profesores[2] = "Marta";
        profesores[3] = "Martina";

        // aquí se recuerda que una matriz de doubles de 3x3
        // también se podría declarar primero vacía y luego rellenar.
        // Ejemplo comentado:
        // double[][] notas = new double[3][3];

        // Otra forma de crear una matriz: inicialización directa.
        // Esta matriz tiene 3 filas y 3 columnas.
        double[][] notas =  {
                {8.5, 7.0, 6.5},
                {6.0, 10.0, 6.7},
                {9.5, 8.9, 5.7}
                // Si una fila tuviera distinto tamaño, dejaría de ser regular.
                // Por ejemplo {9.5} haría una matriz irregular.
                // En ese caso seguiría siendo un array bidimensional,
                // pero ya no sería estrictamente una matriz 3x3.
        };


        // Se crea otra matriz de 3 filas y 3 columnas.
        // Todas las posiciones empiezan con 0.0
        double[][] notas2 = new double[3][3];

        // Se asigna un valor solo a la posición fila 0, columna 0.
        // El resto de posiciones siguen valiendo 0.0
        notas2[0][0] = 8.5;


        // Llamada al método recorrerMatriz, pasándole la matriz notas.
        // Este método imprimirá todos sus elementos por pantalla.
        recorrerMatriz(notas);


    }

    // Método que recibe una matriz de doubles y la recorre completa.
    // "matriz" es un parámetro: el nombre que recibe dentro del método.
    public static void recorrerMatriz(double[][] matriz){

        // Bucle exterior: recorre las filas.
        // matriz.length devuelve el número de filas.
        for (int i = 0; i < matriz.length; i++){

            // Bucle interior: recorre las columnas de cada fila.
            // En tu código has puesto matriz[0].length, que funciona
            // si todas las filas tienen el mismo número de columnas.
            // Pero si la matriz fuera irregular, sería mejor usar matriz[i].length
            // para adaptarse al tamaño real de cada fila.
            for(int j = 0; j < matriz[0].length; j++){

                // Se imprime el elemento de la fila i y la columna j.
                // matriz[i][j] significa:
                //   i -> fila
                //   j -> columna
                System.out.print(" " + matriz[i][j] + " ");

            }

            // Cuando termina una fila, se hace un salto de línea
            // para que la siguiente fila se imprima debajo.
            System.out.println("");
        }
    }

    // Método que muestra elementos de un array de String.
    // Recibe:
    // - elementos: el array a mostrar
    // - numElementos: cuántos elementos queremos recorrer realmente
    public static void mostrarElementos(String[] elementos, int numElementos) {

        // Muestra un texto por pantalla.
        System.out.println("Lista de alumnos");


        // Recorre el array desde la posición 0 hasta numElementos - 1.
        // Esto es útil cuando el array tiene más tamaño del que realmente usamos.
        // Por ejemplo, profesores tiene tamaño 10 pero quizá solo 4 están ocupados.
        for (int i = 0; i < numElementos; i++) {

            // Muestra cada elemento separado por espacios.
            System.out.print(elementos[i] + " ");
        }



    }


    // Método que muestra todos los elementos de un array usando for-each.
    public static void mostrarConForEach(String[] elementos){

        // Mensaje de cabecera.
        System.out.println("Lista:");

        // Bucle for-each:
        // recorre directamente cada elemento del array sin usar índices.
        // En cada vuelta, "elemento" contiene uno de los valores del array.
        for (String elemento : elementos) {

            // Comprobamos que el elemento no sea null.
            // Esto es importante si el array tiene posiciones vacías,
            // como ocurre con profesores si solo llenamos algunas.
            if (elemento != null) {

                // Muestra el elemento con un guion delante.
                System.out.println("- " + elemento);
            }
        }
    }

    // Método mejorado para mostrar elementos con numeración.
    public static void mostrarElementosMejorada(String[] elementos) {

        // Texto de presentación.
        System.out.println("Lista de alumnos");

        // Recorre todo el array usando índices.
        for (int i = 0; i < elementos.length; i++) {

            // Solo imprime las posiciones que no están vacías.
            if (elementos[i] != null ) {

                // Muestra el número del elemento y su contenido.
                // (i + 1) se usa para numerar desde 1 visualmente,
                // aunque internamente el índice real empieza en 0.
                System.out.print("Número: " + (i + 1) + " " + elementos[i] + " ");
            }
        }

    }
}