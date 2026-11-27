package br.escola.bibliohaydee.model;

public class Autor {
    private String nome;
    private String nacionalidade;
    private int anoNascimento;

    // Construtor sem parâmetros exigido na Semana 1.
    public Autor() {
    }

    public String getNome() {
        return nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public boolean setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }

        this.nome = nome.trim();
        return true;
    }

    public boolean setNacionalidade(String nacionalidade) {
        if (nacionalidade == null || nacionalidade.trim().isEmpty()) {
            return false;
        }

        this.nacionalidade = nacionalidade.trim();
        return true;
    }

    public boolean setAnoNascimento(int anoNascimento) {
        if (anoNascimento <= 0) {
            return false;
        }

        this.anoNascimento = anoNascimento;
        return true;
    }

    @Override
    public String toString() {
        return "Autor: " + nome
                + " | Nacionalidade: " + nacionalidade
                + " | Ano de nascimento: " + anoNascimento;
    }
}