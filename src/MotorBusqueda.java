import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;
import java.io.*;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class MotorBusqueda {
    private static final Logger LOGGER = Logger.getLogger(MotorBusqueda.class.getName());

    private List<Libro> libros;
    private final String RUTA_ARCHIVO = "src/books/books.txt";
    private final  String ARCHIVO_SERIALIZACION = "biblioteca.dat";

    public boolean cargarEstado() {
        File archivo = new File(ARCHIVO_SERIALIZACION);

        if (!archivo.exists()) {
            LOGGER.info("Archivo de estado no encontrado. Se cargará desde books.txt.");
            return false;
        }

        LOGGER.info("Iniciando la carga del estado previamente guardado.");

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO_SERIALIZACION))) {


            this.libros = (List<Libro>) ois.readObject();

            System.out.println(" Estado de la biblioteca restaurado con éxito desde: " + ARCHIVO_SERIALIZACION);
            LOGGER.info("Estado de la biblioteca restaurado con " + this.libros.size() + " libros.");
            return true;

        } catch (IOException | ClassNotFoundException e) {

            System.err.println(" ERROR al cargar el estado: " + e.getMessage());
            LOGGER.severe("Error durante la carga del estado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Guarda el estado actual de la lista de libros en un archivo usando serialización.
     */
    public void guardarEstado() {
        LOGGER.info("Iniciando el guardado del estado de la biblioteca.");

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO_SERIALIZACION))) {


            oos.writeObject(this.libros);

            System.out.println("Estado de la biblioteca guardado con éxito en: " + ARCHIVO_SERIALIZACION);
            LOGGER.info("Estado de la biblioteca guardado (" + this.libros.size() + " libros).");

        } catch (IOException e) {
            System.err.println(" ERROR al guardar el estado: " + e.getMessage());
            LOGGER.severe("Error durante el guardado del estado: " + e.getMessage());
        }
    }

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
        LOGGER.info("Inicio de la ordenación de libros con Bubble Sort.");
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
        LOGGER.info("Ordenación de libros finalizada. Total de libros: " + libros.size());
    }
    public MotorBusqueda() {

        configurarLogger();

        this.libros = new ArrayList<>();
        boolean estadoCargado = cargarEstado();
        if (!estadoCargado) {
        cargarLibrosDesdeArchivo();
        }
        LOGGER.info("Sistema de Motor de Búsqueda inicializado. Libros totales: " + libros.size());
    }
    private void configurarLogger() {
        try {
            FileHandler fh = new FileHandler("auditoria_log.txt", true);
            fh.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fh);
            LOGGER.setLevel(java.util.logging.Level.INFO);
        } catch (IOException e) {
            System.err.println("Error al configurar el archivo de registro. El logging puede fallar.");
            LOGGER.severe("Error al configurar FileHandler: " + e.getMessage());
        }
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
        LOGGER.info("Búsqueda iniciada. Palabra clave: '" + keyword + "'.");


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

        LOGGER.info("Búsqueda finalizada. Encontrados: " + resultados.size() + " libros.");
        return resultados;



    }}
