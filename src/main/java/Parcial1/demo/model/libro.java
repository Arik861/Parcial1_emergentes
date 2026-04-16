package Parcial1.demo.model;

public class libro {

    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anio;
    private String genero;

    public libro(Long id, String titulo, String autor, String isbn, int anio, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anio = anio;
        this.genero = genero;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public int getAnio() { return anio; }
    public String getGenero() { return genero; }
}