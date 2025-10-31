import java.util.Scanner;
import java.util.List;
import java.util.Comparator;

public class MotorBusquedaApp {
    private static MotorBusqueda motor;
    private static Scanner scanner;


    public static void main(String[] args) {
        motor = new MotorBusqueda();
        scanner = new Scanner(System.in);

        System.out.println("Bienvenido al Motor de Búsqueda de la Biblioteca.");

        ejecutarMenuPrincipal();
    }

    public static class ComparadorLibroPorTitulo implements Comparator<Libro> {
        @Override
        public int compare(Libro libro1, Libro libro2) {
            return libro1.getTitulo().compareToIgnoreCase(libro2.getTitulo());
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Ver todos los libros");
        System.out.println("2. Buscar libros por palabra clave (Título/Autor)");
        System.out.println("3. Ordenar libros por Título (Bubble Sort)");
        System.out.println("4. Guardar estado de la biblioteca (Próximo paso)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");

    }

    private static void ejecutarMenuPrincipal() {
        int opcion;
        do {
            mostrarMenu(); // Llama a la versión corregida
            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        motor.mostrarLibros(motor.getLibros());
                        break;
                    case 2:
                        System.out.print("Ingrese la palabra clave buscar: ");
                        String keyword = scanner.nextLine();
                        List<Libro> resultados = motor.buscarLibros(keyword);
                        motor.mostrarLibros(resultados);
                        break;
                    case 3:
                        motor.bubbleSort(new ComparadorLibroPorTitulo());
                        motor.mostrarLibros(motor.getLibros());
                        break;
                    case 4:
                        motor.guardarEstado();
                        break;
                    case 0:
                        System.out.println("Guardando estado antes de salir...");
                        motor.guardarEstado();
                        System.out.println("\n¡Gracias por usar el Motor de Búsqueda! Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                opcion = -1;
            }
        } while (opcion != 0);

        scanner.close();
    }
}





