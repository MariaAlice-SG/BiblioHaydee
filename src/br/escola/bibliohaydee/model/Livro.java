package br.escola.bibliohaydee.model;

public class Livro {
    private String titulo;
    private String isbn;
    private Autor autor;
    private Integer anoPublicacao;
    private String genero;
    private boolean disponivel;

    // Construtor completo.
    public Livro(String titulo, String isbn, Autor autor,
                 Integer anoPublicacao, String genero) {

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("O ISBN não pode ser vazio.");
        }

        if (autor == null || autor.getNome() == null
                || autor.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O livro precisa de um autor cadastrado.");
        }

        if (anoPublicacao == null || anoPublicacao <= 0) {
            throw new IllegalArgumentException("O ano de publicação deve ser válido.");
        }

        this.titulo = titulo.trim();
        this.isbn = isbn.trim();
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;

        this.genero = (genero == null || genero.trim().isEmpty())
                ? "Não informado" : genero.trim();

        this.disponivel = true;
    }

    // Construtor alternativo: gênero padrão.
    public Livro(String titulo, String isbn, Autor autor,
                 Integer anoPublicacao) {
        this(titulo, isbn, autor, anoPublicacao, "Não informado");
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public Autor getAutor() {
        return autor;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public String getGenero() {
        return genero;
    }

    // Ação de domínio: emprestar o livro.
    public boolean emprestar() {
        if (!disponivel) {
            return false;
        }

        disponivel = false;
        return true;
    }

    // Apenas consulta a disponibilidade.
    public boolean estaDisponivel() {
        return disponivel;
    }

    @Override
    public String toString() {
        return "Título: " + titulo
                + " | ISBN: " + isbn
                + " | Autor: " + autor.getNome()
                + " | Ano: " + anoPublicacao
                + " | Gênero: " + genero
                + " | Disponibilidade: "
                + (disponivel ? "Disponível" : "Emprestado");
    }
}