package br.escola.bibliohaydee.app;

import br.escola.bibliohaydee.model.Autor;
import br.escola.bibliohaydee.model.Emprestimo;
import br.escola.bibliohaydee.model.Livro;
import br.escola.bibliohaydee.model.Usuario;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ArrayList<Autor> autores = new ArrayList<>();
    private static final ArrayList<Livro> livros = new ArrayList<>();
    private static final ArrayList<Usuario> usuarios = new ArrayList<>();
    private static final ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public static void main(String[] args) {

        carregarAcervoInicial();

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarUsuario();
                case 2 -> listarUsuarios();
                case 3 -> alterarUsuario();
                case 4 -> listarAcervo();
                case 5 -> pesquisarPorTitulo();
                case 6 -> pesquisarPorAutor();
                case 7 -> gerarRelatorio();
                case 8 -> registrarEmprestimo();
                case 9 -> consultarDisponibilidade();
                case 0 -> System.out.println("Encerrando o BiblioHaydee.");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n========== BIBLIOHAYDEE ==========");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Alterar usuário");
        System.out.println("4 - Listar acervo");
        System.out.println("5 - Pesquisar livro por título");
        System.out.println("6 - Pesquisar livro por autor");
        System.out.println("7 - Gerar relatório do acervo");
        System.out.println("8 - Registrar empréstimo");
        System.out.println("9 - Consultar disponibilidade por ISBN");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static int lerInteiroPositivo(String mensagem) {
        while (true) {
            int valor = lerInteiro(mensagem);

            if (valor > 0) {
                return valor;
            }

            System.out.println("Digite um número maior que zero.");
        }
    }

    // Carrega os seis livros indicados na Semana 4.
    private static void carregarAcervoInicial() {
        adicionarLivroInicial(
                "Dom Casmurro", "9780000000001",
                "Machado de Assis", "Brasileira",
                1839, 1899, "Romance"
        );

        adicionarLivroInicial(
                "Memórias Póstumas de Brás Cubas", "9780000000002",
                "Machado de Assis", "Brasileira",
                1839, 1881, "Romance"
        );

        adicionarLivroInicial(
                "Quincas Borba", "9780000000003",
                "Machado de Assis", "Brasileira",
                1839, 1891, "Romance"
        );

        adicionarLivroInicial(
                "Vidas Secas", "9780000000004",
                "Graciliano Ramos", "Brasileira",
                1892, 1938, "Romance"
        );

        adicionarLivroInicial(
                "O Cortiço", "9780000000005",
                "Aluísio Azevedo", "Brasileira",
                1857, 1890, "Romance"
        );

        adicionarLivroInicial(
                "Capitães da Areia", "9780000000006",
                "Jorge Amado", "Brasileira",
                1912, 1937, "Romance"
        );
    }

    private static void adicionarLivroInicial(
            String titulo,
            String isbn,
            String nomeAutor,
            String nacionalidade,
            int anoNascimento,
            int anoPublicacao,
            String genero) {

        Autor autor = buscarAutorPorNome(nomeAutor);

        if (autor == null) {
            autor = new Autor();
            autor.setNome(nomeAutor);
            autor.setNacionalidade(nacionalidade);
            autor.setAnoNascimento(anoNascimento);

            autores.add(autor);
        }

        livros.add(new Livro(
                titulo, isbn, autor, anoPublicacao, genero
        ));
    }

    private static Autor buscarAutorPorNome(String nome) {
        for (Autor autor : autores) {
            if (autor.getNome().equalsIgnoreCase(nome.trim())) {
                return autor;
            }
        }

        return null;
    }

    // Cadastro de usuários.
    private static void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de usuário ---");

        String nome;

        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine();

            if (!Usuario.nomeValido(nome)) {
                System.out.println("Nome inválido. Digite novamente.");
            }

        } while (!Usuario.nomeValido(nome));

        String matricula;

        do {
            System.out.print("Matrícula: ");
            matricula = scanner.nextLine().trim();

            if (matricula.isEmpty()) {
                System.out.println("A matrícula não pode ser vazia.");
            }

        } while (matricula.isEmpty());

        String tipo;

        while (true) {
            System.out.print("Tipo (ALUNO/PROFESSOR): ");
            tipo = scanner.nextLine().trim();

            if (tipo.equalsIgnoreCase("ALUNO")
                    || tipo.equalsIgnoreCase("PROFESSOR")) {
                break;
            }

            System.out.println("Tipo inválido. Digite ALUNO ou PROFESSOR.");
        }

        Usuario usuario;

        while (true) {
            System.out.print("Definir o limite? (S/N): ");
            String resposta = scanner.nextLine().trim();

            if (resposta.equalsIgnoreCase("N")) {
                usuario = new Usuario(nome, matricula, tipo);
                break;

            } else if (resposta.equalsIgnoreCase("S")) {
                int limite = lerInteiroPositivo("Limite de empréstimos: ");

                usuario = new Usuario(
                        nome, matricula, tipo, limite
                );

                break;

            } else {
                System.out.println("Digite S para sim ou N para não.");
            }
        }

        usuarios.add(usuario);

        System.out.println("Usuário cadastrado com sucesso!");
        System.out.println(usuario);
    }

    // Lista os usuários cadastrados.
    private static void listarUsuarios() {
        System.out.println("\n--- Usuários cadastrados ---");

        if (usuarios.isEmpty()) {
            System.out.println("Não há usuários cadastrados.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    // Busca usuário pela matrícula.
    private static Usuario buscarUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equals(matricula.trim())) {
                return usuario;
            }
        }

        return null;
    }

    // Altera nome ou limite de empréstimos.
    private static void alterarUsuario() {
        System.out.println("\n--- Alterar usuário ---");

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine().trim();

        Usuario usuario = buscarUsuario(matricula);

        if (usuario == null) {
            System.out.println(
                    "Usuário não localizado. Nenhuma alteração feita."
            );
            return;
        }

        System.out.println(usuario);

        System.out.println("1 - Alterar nome");
        System.out.println("2 - Alterar limite de empréstimos");

        int opcao = lerInteiro("Escolha: ");

        if (opcao == 1) {
            System.out.print("Novo nome: ");
            String novoNome = scanner.nextLine();

            if (usuario.setNome(novoNome)) {
                System.out.println("Nome atualizado com sucesso.");
            } else {
                System.out.println(
                        "Nome inválido. Nenhuma alteração feita."
                );
            }

        } else if (opcao == 2) {
            int novoLimite = lerInteiro("Novo limite: ");

            if (usuario.setLimiteEmprestimos(novoLimite)) {
                System.out.println("Limite atualizado com sucesso.");
            } else {
                System.out.println(
                        "Limite inválido. Nenhuma alteração feita."
                );
            }

        } else {
            System.out.println(
                    "Opção inválida. Nenhuma alteração feita."
            );
        }
    }

    // Lista o acervo.
    private static void listarAcervo() {
        System.out.println("\n--- Acervo ---");

        if (livros.isEmpty()) {
            System.out.println("O acervo está vazio.");
            return;
        }

        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    // RF-006: pesquisa por parte do título.
    private static void pesquisarPorTitulo() {
        System.out.println("\n--- Pesquisa por título ---");

        System.out.print("Digite parte do título: ");
        String termo = scanner.nextLine()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (termo.isEmpty()) {
            System.out.println(
                    "O termo de pesquisa não pode ser vazio."
            );
            return;
        }

        boolean encontrou = false;

        for (Livro livro : livros) {
            String titulo = livro.getTitulo()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            if (titulo.contains(termo)) {
                System.out.println(livro);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println(
                    "Não há resultados para essa pesquisa."
            );
        }
    }

    // RF-007: pesquisa pelo nome completo ou por uma palavra do nome.
    private static void pesquisarPorAutor() {
        System.out.println("\n--- Pesquisa por autor ---");

        System.out.print("Digite o nome ou sobrenome do autor: ");
        String termo = scanner.nextLine()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (termo.isEmpty()) {
            System.out.println(
                    "O nome do autor não pode ser vazio."
            );
            return;
        }

        boolean encontrou = false;

        for (Livro livro : livros) {
            String nomeAutor = livro.getAutor()
                    .getNome()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            boolean corresponde = nomeAutor.equals(termo);

            String[] partesNome = nomeAutor.split("\\s+");

            for (String parte : partesNome) {
                if (parte.equals(termo)) {
                    corresponde = true;
                    break;
                }
            }

            // Sobrenomes iguais podem corresponder a mais de um autor.
            if (corresponde) {
                System.out.println(livro);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Autor não encontrado.");
        }
    }

    // RF-008: relatório utilizando StringBuilder.
    private static void gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();

        relatorio.append("========== RELATÓRIO DO ACERVO ==========\n");

        if (livros.isEmpty()) {
            relatorio.append("Não há livros no acervo.\n");

        } else {
            int numero = 1;

            for (Livro livro : livros) {
                relatorio.append(numero).append(". ")
                        .append("Título: ")
                        .append(livro.getTitulo())
                        .append(" | Autor: ")
                        .append(livro.getAutor().getNome())
                        .append(" | Disponibilidade: ")
                        .append(livro.estaDisponivel()
                                ? "Disponível" : "Emprestado")
                        .append("\n");

                numero++;
            }

            relatorio.append("Total de livros: ")
                    .append(livros.size())
                    .append("\n");
        }

        System.out.println(relatorio.toString());
    }

    // Busca livro pelo ISBN.
    private static Livro buscarLivroPorIsbn(String isbn) {
        for (Livro livro : livros) {
            if (livro.getIsbn().equals(isbn.trim())) {
                return livro;
            }
        }

        return null;
    }

    // RF-009: registra um empréstimo.
    private static void registrarEmprestimo() {
        System.out.println("\n--- Registrar empréstimo ---");

        System.out.print("ISBN do livro: ");
        String isbn = scanner.nextLine().trim();

        Livro livro = buscarLivroPorIsbn(isbn);

        if (livro == null) {
            System.out.println(
                    "Livro não encontrado. Empréstimo não realizado."
            );
            return;
        }

        System.out.print("Matrícula do usuário: ");
        String matricula = scanner.nextLine().trim();

        Usuario usuario = buscarUsuario(matricula);

        if (usuario == null) {
            System.out.println(
                    "Usuário não encontrado. Empréstimo não realizado."
            );
            return;
        }

        if (!usuario.podeEmprestar()) {
            System.out.println(
                    "Usuário atingiu o limite de empréstimos."
            );
            return;
        }

        if (!livro.emprestar()) {
            System.out.println(
                    "Livro indisponível. Empréstimo não realizado."
            );
            return;
        }

        usuario.registrarEmprestimo();

        Emprestimo emprestimo = new Emprestimo(livro, usuario);

        emprestimos.add(emprestimo);

        System.out.println("Empréstimo registrado com sucesso!");
        System.out.println(emprestimo);
    }

    // RF-010: consulta a disponibilidade pelo ISBN.
    private static void consultarDisponibilidade() {
        System.out.println("\n--- Consultar disponibilidade ---");

        System.out.print("ISBN do livro: ");
        String isbn = scanner.nextLine().trim();

        Livro livro = buscarLivroPorIsbn(isbn);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (livro.estaDisponivel()) {
            System.out.println("O livro está disponível.");
        } else {
            System.out.println("O livro está emprestado.");
        }
    }
}


