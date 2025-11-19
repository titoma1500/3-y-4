package ec.edu.uta.autor.models;

public class Libro {
    private String id;
    private String titulo;
    private String idAutor;

    public Libro() {}

    public Libro(String id, String titulo, String idAutor) {
        this.id = id;
        this.titulo = titulo;
        this.idAutor = idAutor;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getIdAutor() { return idAutor; }
    public void setIdAutor(String idAutor) { this.idAutor = idAutor; }
}
