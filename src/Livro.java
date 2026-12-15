import java.util.ArrayList;

public class Livro {

    private String titulo;
    private String autor;
    private String isbn;
    private ArrayList<Exemplar> exemplares = new ArrayList<>();

    public Livro(String titulo, String autor, String isbn) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O titulo nao pode ser vazio.");
        }
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("O autor nao pode ser vazio.");
        }
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("O ISBN nao pode ser vazio.");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public ArrayList<Exemplar> getExemplares() {
        return exemplares;
    }

    public void adicionarExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
    }

    public int contarExemplares() {
        return exemplares.size();
    }

    public int contarDisponiveis() {
        int total = 0;
        for (Exemplar e : exemplares) {
            if (e.isDisponivel()) {
                total++;
            }
        }
        return total;
    }

    public boolean temExemplarDisponivel() {
        return contarDisponiveis() > 0;
    }

    @Override
    public String toString() {
        return titulo + " | " + autor + " | ISBN " + isbn
                + " | exemplares disponiveis: " + contarDisponiveis() + "/" + contarExemplares();
    }
}
