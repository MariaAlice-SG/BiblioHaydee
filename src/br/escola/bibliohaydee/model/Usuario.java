package br.escola.bibliohaydee.model;

public class Usuario {
    public static final int LIMITE_PADRAO = 3;

    private String nome;
    private String matricula;
    private String tipo;
    private Integer limiteEmprestimos;
    private Integer emprestimosAtivos;

    // Construtor completo.
    public Usuario(String nome, String matricula,
                   String tipo, int limiteEmprestimos) {

        if (!nomeValido(nome)) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }

        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("A matrícula não pode ser vazia.");
        }

        if (!tipoValido(tipo)) {
            throw new IllegalArgumentException("O tipo deve ser ALUNO ou PROFESSOR.");
        }

        if (!limiteValido(limiteEmprestimos)) {
            throw new IllegalArgumentException("O limite deve ser maior que zero.");
        }

        this.nome = nome.trim();
        this.matricula = matricula.trim();
        this.tipo = tipo.trim().toUpperCase();
        this.limiteEmprestimos = limiteEmprestimos;
        this.emprestimosAtivos = 0;
    }

    // Construtor alternativo com limite padrão.
    public Usuario(String nome, String matricula, String tipo) {
        this(nome, matricula, tipo, LIMITE_PADRAO);
    }

    public static boolean nomeValido(String nome) {
        return nome != null && !nome.trim().isEmpty();
    }

    public static boolean limiteValido(int limiteEmprestimos) {
        return limiteEmprestimos >= 1;
    }

    private static boolean tipoValido(String tipo) {
        if (tipo == null) {
            return false;
        }

        String tipoNormalizado = tipo.trim();

        return tipoNormalizado.equalsIgnoreCase("ALUNO")
                || tipoNormalizado.equalsIgnoreCase("PROFESSOR");
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTipo() {
        return tipo;
    }

    public Integer getLimiteEmprestimos() {
        return limiteEmprestimos;
    }

    public Integer getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public boolean setNome(String nome) {
        if (!nomeValido(nome)) {
            return false;
        }

        this.nome = nome.trim();
        return true;
    }

    public boolean setLimiteEmprestimos(int limiteEmprestimos) {
        if (!limiteValido(limiteEmprestimos)) {
            return false;
        }

        this.limiteEmprestimos = limiteEmprestimos;
        return true;
    }

    public boolean podeEmprestar() {
        return emprestimosAtivos < limiteEmprestimos;
    }

    public void registrarEmprestimo() {
        emprestimosAtivos++;
    }

    @Override
    public String toString() {
        return "Nome: " + nome
                + " | Matrícula: " + matricula
                + " | Tipo: " + tipo
                + " | Limite: " + limiteEmprestimos
                + " | Empréstimos ativos: " + emprestimosAtivos;
    }
}