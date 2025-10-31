import java.io.Serializable;

public class Libro implements Serializable {
    //es buena practica incluir un serialversionUID para el control de versiones
    private static final long serialVersionUID = 1L;
    private final int AnioPublicacion;

    private String titulo;
    private String autor;
    private int anioPublication;

    //constructor
    public Libro(String titulo, String autor, int anioPublication) {
        this.titulo = titulo;
        this.autor = autor;
        this.AnioPublicacion = anioPublication;
    }


    public String getTitulo() {
        return titulo;
    }

    public int getAnioPublication() {
        return anioPublication;

        //Setters
    }

    @Override
    public String toString() {
        return String.format("Título: %s | Autor: %s | Año: %d",
                titulo, autor, anioPublication);
    }

    public String getAutor() {
        return "";
    }
}
