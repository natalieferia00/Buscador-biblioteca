import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;

public class MotorBusqueda {
    private List<Libro> libros;
    private final String RUTA_ARCHIVO = "src/books/books.txt";
    private final  String ARCHIVO_SERIALIZACION = "biblioteca.dat";

    public void mostrarLibros(List<Libro> lista) {
        if (lista.isEmpty()) {
            System.out.println(" No hay libros para mostrar en la lista actual.");
            return;
        }
        System.out.println("\n--- LISTA DE LIBROS (" + lista.size() + " en total) ---");

        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
        System.out.println("-----------------------------------------\n");
    }

    public void bubbleSort(Comparator<Libro> comparador) {
        int n = libros.size();
        boolean intercambio;

        for (int i = 0; i < n - 1; i++) {
            intercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {


                if (comparador.compare(libros.get(j), libros.get(j + 1)) > 0) {


                    Collections.swap(libros, j, j + 1);
                    intercambio = true;
                }



            }



            if (!intercambio) {
                break;
            }
            
        }
        System.out.println("La lista de libros ha sido ordenada.");
    }
    public MotorBusqueda() {



        this.libros = new ArrayList<>();
        cargarLibrosDesdeArchivo();


    }


    private void cargarLibrosDesdeArchivo() {
        System.out.println("Cargando libros desde: " + RUTA_ARCHIVO);

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) continue;


                String[] partes = linea.split(",");

                if (partes.length == 3) {
                    try {
                        String titulo = partes[0].trim();
                        String autor = partes[1].trim();

                        int anio = Integer.parseInt(partes[2].trim());

                        Libro libro = new Libro(titulo, autor, anio);
                        this.libros.add(libro);

                    } catch (NumberFormatException e) {
                        System.err.println("Error al parsear el año de publicación en la línea: " + linea);
                    }
                } else {
                    System.err.println("Formato de línea incorrecto (esperado Título,Autor,Año): " + linea);
                }
            }
            System.out.println("Carga finalizada. Total de libros: " + libros.size());

        } catch (IOException e) {

            System.err.println("ERROR: No se pudo leer el archivo de libros " + RUTA_ARCHIVO);
            e.printStackTrace();
        }
    }


    public List<Libro> getLibros() {
        return libros;
    }

    public List<Libro> buscarLibros(String keyword) {
        List<Libro> resultados = new ArrayList<>();


        String claveBusqueda = keyword.toLowerCase().trim();


        if (claveBusqueda.isEmpty()) {
            System.out.println("La palabra clave no puede estar vacía.");
            return resultados;
        }

        System.out.println("Buscando libros que coincidan con: '" + keyword + "'...");


        for (Libro libro : this.libros) {


            String tituloLowerCase = libro.getTitulo().toLowerCase();
            String autorLowerCase = libro.getAutor().toLowerCase();


            if (tituloLowerCase.contains(claveBusqueda) || autorLowerCase.contains(claveBusqueda)) {
                resultados.add(libro);
            }
        }

        return resultados;


    }}
