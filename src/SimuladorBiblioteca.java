import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class SimuladorBiblioteca {

    static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        carregarDadosExemplo();

        try {
            int opcao;
            do {
                System.out.println();
                System.out.println("=== Biblioteca Universitaria (dia " + biblioteca.getDiaAtual() + ") ===");
                System.out.println("1 - Entrar como Membro");
                System.out.println("2 - Entrar como Bibliotecario");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = lerInteiro(entrada);

                switch (opcao) {
                    case 1 -> menuMembro(entrada);
                    case 2 -> menuBibliotecario(entrada);
                    case 0 -> System.out.println("Encerrando o sistema.");
                    default -> System.out.println("Opcao invalida.");
                }
            } while (opcao != 0);
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Entrada encerrada. Fechando o sistema.");
        }

        entrada.close();
    }

    // ---------- menus ----------

    static void menuMembro(Scanner entrada) {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- Menu do Membro ---");
            System.out.println("1 - Consultar acervo");
            System.out.println("2 - Reservar livro");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro(entrada);

            switch (opcao) {
                case 1 -> consultarAcervo(entrada);
                case 2 -> reservarLivro(entrada);
                case 0 -> System.out.println("Voltando.");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    static void menuBibliotecario(Scanner entrada) {
        int opcao;
        do {
            System.out.println();
            System.out.println("--- Menu do Bibliotecario ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Cadastrar exemplar");
            System.out.println("3 - Cadastrar membro");
            System.out.println("4 - Realizar emprestimo");
            System.out.println("5 - Processar devolucao");
            System.out.println("6 - Avancar dias (simulacao)");
            System.out.println("7 - Listar acervo e membros");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = lerInteiro(entrada);

            switch (opcao) {
                case 1 -> cadastrarLivro(entrada);
                case 2 -> cadastrarExemplar(entrada);
                case 3 -> cadastrarMembro(entrada);
                case 4 -> realizarEmprestimo(entrada);
                case 5 -> processarDevolucao(entrada);
                case 6 -> avancarDias(entrada);
                case 7 -> listarAcervoEMembros();
                case 0 -> System.out.println("Voltando.");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    // ---------- acoes do membro ----------

    static void consultarAcervo(Scanner entrada) {
        String termo = lerTexto(entrada, "Titulo, autor ou ISBN: ");
        try {
            ArrayList<Livro> encontrados = biblioteca.consultarAcervo(termo);
            if (encontrados.isEmpty()) {
                System.out.println("Nenhum livro encontrado.");
            }
            for (Livro livro : encontrados) {
                System.out.println(livro);
            }
        } catch (BibliotecaException e) {
            System.out.println("Nao foi possivel consultar: " + e.getMessage());
        }
    }

    static void reservarLivro(Scanner entrada) {
        String isbn = lerTexto(entrada, "ISBN do livro: ");
        String matricula = lerTexto(entrada, "Matricula do membro: ");
        try {
            Reserva reserva = biblioteca.reservarLivro(isbn, matricula);
            System.out.println("Reserva registrada: " + reserva);
        } catch (BibliotecaException e) {
            System.out.println("Nao foi possivel reservar: " + e.getMessage());
        }
    }

    // ---------- acoes do bibliotecario ----------

    static void cadastrarLivro(Scanner entrada) {
        String titulo = lerTexto(entrada, "Titulo: ");
        String autor = lerTexto(entrada, "Autor: ");
        String isbn = lerTexto(entrada, "ISBN: ");
        try {
            Livro livro = biblioteca.cadastrarLivro(titulo, autor, isbn);
            System.out.println("Livro cadastrado: " + livro.getTitulo());
        } catch (BibliotecaException | IllegalArgumentException e) {
            System.out.println("Nao foi possivel cadastrar o livro: " + e.getMessage());
        }
    }

    static void cadastrarExemplar(Scanner entrada) {
        String isbn = lerTexto(entrada, "ISBN do livro: ");
        String codigo = lerTexto(entrada, "Codigo de patrimonio: ");
        String estado = lerTexto(entrada, "Estado de conservacao (ex.: bom, regular, ruim): ");
        try {
            Exemplar exemplar = biblioteca.cadastrarExemplar(isbn, codigo, estado);
            System.out.println("Exemplar cadastrado: " + exemplar);
        } catch (BibliotecaException | IllegalArgumentException e) {
            System.out.println("Nao foi possivel cadastrar o exemplar: " + e.getMessage());
        }
    }

    static void cadastrarMembro(Scanner entrada) {
        String nome = lerTexto(entrada, "Nome: ");
        String matricula = lerTexto(entrada, "Matricula: ");
        System.out.print("Tipo (1 - Aluno, 2 - Professor, 3 - Funcionario): ");
        int tipo = lerInteiro(entrada);
        try {
            Membro membro = biblioteca.cadastrarMembro(tipo, nome, matricula);
            System.out.println("Membro cadastrado: " + membro);
        } catch (BibliotecaException | IllegalArgumentException e) {
            System.out.println("Nao foi possivel cadastrar o membro: " + e.getMessage());
        }
    }

    static void realizarEmprestimo(Scanner entrada) {
        String matricula = lerTexto(entrada, "Matricula do membro: ");
        String codigo = lerTexto(entrada, "Codigo de patrimonio do exemplar: ");
        try {
            Emprestimo emprestimo = biblioteca.realizarEmprestimo(matricula, codigo);
            System.out.println("Emprestimo registrado: " + emprestimo);
            System.out.println("Devolver ate o dia " + emprestimo.getPrazoDevolucao() + ".");
        } catch (BibliotecaException e) {
            System.out.println("Emprestimo NEGADO: " + e.getMessage());
        }
    }

    static void processarDevolucao(Scanner entrada) {
        String codigo = lerTexto(entrada, "Codigo de patrimonio do exemplar: ");
        try {
            Emprestimo emprestimo = biblioteca.processarDevolucao(codigo);
            System.out.println("Devolucao registrada de " + emprestimo.getExemplar().getLivro().getTitulo() + ".");

            if (emprestimo.getDiasAtraso() > 0) {
                System.out.printf("Atrasado em %d dia(s). Multa: R$ %.2f%n",
                        emprestimo.getDiasAtraso(), emprestimo.getValorMulta());
                String resposta = lerTexto(entrada, "Aplicar a multa ao membro? (s/n): ");
                if (resposta.equalsIgnoreCase("s")) {
                    biblioteca.aplicarMulta(emprestimo);
                    System.out.printf("Multa aplicada. Total pendente de %s: R$ %.2f%n",
                            emprestimo.getMembro().getNome(), emprestimo.getMembro().getMultaPendente());
                } else {
                    System.out.println("Multa nao aplicada.");
                }
            } else {
                System.out.println("Devolvido dentro do prazo. Sem multa.");
            }

            if (biblioteca.temReservaPendente(emprestimo.getExemplar().getLivro())) {
                System.out.println("Aviso: existe reserva pendente para este livro.");
            }
        } catch (BibliotecaException e) {
            System.out.println("Nao foi possivel processar a devolucao: " + e.getMessage());
        }
    }

    static void avancarDias(Scanner entrada) {
        System.out.print("Quantos dias avancar? ");
        int dias = lerInteiro(entrada);
        try {
            biblioteca.avancarDias(dias);
            System.out.println("Agora e o dia " + biblioteca.getDiaAtual() + ".");
        } catch (BibliotecaException e) {
            System.out.println("Nao foi possivel avancar: " + e.getMessage());
        }
    }

    static void listarAcervoEMembros() {
        System.out.println("Acervo:");
        for (Livro livro : biblioteca.getLivros()) {
            System.out.println("  " + livro);
            for (Exemplar exemplar : livro.getExemplares()) {
                String situacao = exemplar.isDisponivel() ? "disponivel" : "emprestado";
                System.out.println("    - " + exemplar.getCodigoPatrimonio() + " (" + situacao + ")");
            }
        }
        System.out.println("Membros:");
        for (Membro membro : biblioteca.getMembros()) {
            System.out.printf("  %s | emprestimos ativos: %d | multa pendente: R$ %.2f%n",
                    membro, membro.getEmprestimosAtivos(), membro.getMultaPendente());
        }
    }

    // ---------- leitura de dados ----------

    // le um inteiro; se o usuario digitar outra coisa, devolve -1 em vez de quebrar o programa
    static int lerInteiro(Scanner entrada) {
        String linha = entrada.nextLine();
        try {
            return Integer.parseInt(linha.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static String lerTexto(Scanner entrada, String pergunta) {
        System.out.print(pergunta);
        return entrada.nextLine().trim();
    }

    // dados iniciais para facilitar a demonstracao
    static void carregarDadosExemplo() {
        try {
            biblioteca.cadastrarLivro("Java Como Programar", "Deitel", "9780000000001");
            biblioteca.cadastrarLivro("Engenharia de Software", "Sommerville", "9780000000002");
            biblioteca.cadastrarLivro("Clean Code", "Robert Martin", "9780000000003");
            biblioteca.cadastrarLivro("Banco de Dados", "Date", "9780000000004");

            biblioteca.cadastrarExemplar("9780000000001", "P001", "bom");
            biblioteca.cadastrarExemplar("9780000000001", "P002", "regular");
            biblioteca.cadastrarExemplar("9780000000002", "P003", "bom");
            biblioteca.cadastrarExemplar("9780000000003", "P004", "bom");
            biblioteca.cadastrarExemplar("9780000000004", "P005", "bom");

            biblioteca.cadastrarMembro(1, "Ana Souza", "A100");
            biblioteca.cadastrarMembro(2, "Carlos Lima", "P200");
            biblioteca.cadastrarMembro(3, "Marta Reis", "F300");
        } catch (BibliotecaException e) {
            System.out.println("Erro ao carregar dados de exemplo: " + e.getMessage());
        }
    }
}
