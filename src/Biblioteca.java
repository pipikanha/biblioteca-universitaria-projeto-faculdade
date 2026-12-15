import java.util.ArrayList;

public class Biblioteca {

    public static final int PRAZO_PADRAO_DIAS = 14;
    public static final int LIMITE_EMPRESTIMOS = 3;
    public static final double MULTA_POR_DIA = 0.50;

    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Membro> membros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private int diaAtual = 0;

    // ---------- cadastros (UC06 e UC07) ----------

    public Livro cadastrarLivro(String titulo, String autor, String isbn) throws BibliotecaException {
        if (buscarLivro(isbn) != null) {
            throw new BibliotecaException("Ja existe um livro com o ISBN " + isbn + ".");
        }
        Livro livro = new Livro(titulo, autor, isbn);
        livros.add(livro);
        return livro;
    }

    public Exemplar cadastrarExemplar(String isbn, String codigoPatrimonio, String estadoConservacao)
            throws BibliotecaException {
        Livro livro = buscarLivro(isbn);
        if (livro == null) {
            throw new BibliotecaException("Livro com ISBN " + isbn + " nao encontrado. Cadastre o livro primeiro.");
        }
        if (buscarExemplar(codigoPatrimonio) != null) {
            throw new BibliotecaException("Ja existe um exemplar com o codigo " + codigoPatrimonio + ".");
        }
        Exemplar exemplar = new Exemplar(codigoPatrimonio, estadoConservacao, livro);
        livro.adicionarExemplar(exemplar);
        return exemplar;
    }

    // tipo: 1 = aluno, 2 = professor, 3 = funcionario
    public Membro cadastrarMembro(int tipo, String nome, String matricula) throws BibliotecaException {
        if (buscarMembro(matricula) != null) {
            throw new BibliotecaException("Ja existe um membro com a matricula " + matricula + ".");
        }
        Membro membro;
        if (tipo == 1) {
            membro = new Aluno(nome, matricula);
        } else if (tipo == 2) {
            membro = new Professor(nome, matricula);
        } else if (tipo == 3) {
            membro = new Funcionario(nome, matricula);
        } else {
            throw new BibliotecaException("Tipo de membro invalido. Use 1, 2 ou 3.");
        }
        membros.add(membro);
        return membro;
    }

    // ---------- UC01 - consultar acervo ----------

    public ArrayList<Livro> consultarAcervo(String termo) throws BibliotecaException {
        if (termo == null || termo.isBlank()) {
            throw new BibliotecaException("Digite um titulo, autor ou ISBN para buscar.");
        }
        String busca = termo.toLowerCase();
        ArrayList<Livro> encontrados = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(busca)
                    || livro.getAutor().toLowerCase().contains(busca)
                    || livro.getIsbn().toLowerCase().contains(busca)) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    // ---------- UC02 - realizar emprestimo ----------

    public Emprestimo realizarEmprestimo(String matricula, String codigoPatrimonio) throws BibliotecaException {
        Membro membro = buscarMembro(matricula);
        Exemplar exemplar = buscarExemplar(codigoPatrimonio);

        // A3 - membro ou exemplar nao encontrado
        if (membro == null) {
            throw new BibliotecaException("Membro com matricula " + matricula + " nao encontrado.");
        }
        if (exemplar == null) {
            throw new BibliotecaException("Exemplar " + codigoPatrimonio + " nao encontrado.");
        }
        // A2 - exemplar indisponivel (RF08)
        if (!exemplar.isDisponivel()) {
            throw new BibliotecaException("Exemplar indisponivel: ja esta emprestado. O membro pode reservar o livro.");
        }
        // A1 - limite de emprestimos (RF07)
        if (!membro.podeEmprestar()) {
            throw new BibliotecaException("Limite de " + membro.getLimiteEmprestimos()
                    + " emprestimos ativos atingido.");
        }

        Emprestimo emprestimo = new Emprestimo(exemplar, membro, diaAtual);
        exemplar.emprestar();
        membro.registrarEmprestimo();
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    // ---------- UC03 - reservar livro ----------

    public Reserva reservarLivro(String isbn, String matricula) throws BibliotecaException {
        Livro livro = buscarLivro(isbn);
        Membro membro = buscarMembro(matricula);

        // A3 - livro nao encontrado
        if (livro == null) {
            throw new BibliotecaException("Livro com ISBN " + isbn + " nao encontrado no acervo.");
        }
        if (membro == null) {
            throw new BibliotecaException("Membro com matricula " + matricula + " nao encontrado.");
        }
        if (livro.contarExemplares() == 0) {
            throw new BibliotecaException("O livro nao tem exemplares cadastrados.");
        }
        // A1 - ha exemplar livre, entao nao precisa reservar (RF13)
        if (livro.temExemplarDisponivel()) {
            throw new BibliotecaException("Reserva negada: o livro tem exemplar disponivel. Faca o emprestimo direto.");
        }
        // A2 - reserva duplicada
        for (Reserva r : reservas) {
            if (r.getLivro() == livro && r.getMembro() == membro) {
                throw new BibliotecaException("Este membro ja tem uma reserva para este livro.");
            }
        }

        Reserva reserva = new Reserva(livro, membro, diaAtual);
        reservas.add(reserva);
        return reserva;
    }

    // ---------- UC04 - processar devolucao ----------

    public Emprestimo processarDevolucao(String codigoPatrimonio) throws BibliotecaException {
        Exemplar exemplar = buscarExemplar(codigoPatrimonio);
        if (exemplar == null) {
            throw new BibliotecaException("Exemplar " + codigoPatrimonio + " nao encontrado.");
        }
        // A2 - exemplar sem emprestimo ativo
        Emprestimo emprestimo = buscarEmprestimoAtivo(exemplar);
        if (emprestimo == null) {
            throw new BibliotecaException("Nao ha emprestimo ativo para o exemplar " + codigoPatrimonio + ".");
        }

        emprestimo.encerrar(diaAtual);
        exemplar.devolver();
        emprestimo.getMembro().registrarDevolucao();
        return emprestimo;
    }

    // ---------- UC05 - aplicar multa por atraso ----------

    public void aplicarMulta(Emprestimo emprestimo) throws BibliotecaException {
        if (emprestimo.getValorMulta() <= 0) {
            throw new BibliotecaException("Este emprestimo nao tem multa.");
        }
        if (emprestimo.isMultaAplicada()) {
            throw new BibliotecaException("A multa deste emprestimo ja foi aplicada.");
        }
        emprestimo.getMembro().adicionarMulta(emprestimo.getValorMulta());
        emprestimo.marcarMultaAplicada();
    }

    // usado depois da devolucao (A3 do UC04)
    public boolean temReservaPendente(Livro livro) {
        for (Reserva r : reservas) {
            if (r.getLivro() == livro) {
                return true;
            }
        }
        return false;
    }

    // ---------- simulacao do tempo ----------

    public void avancarDias(int dias) throws BibliotecaException {
        if (dias <= 0) {
            throw new BibliotecaException("Informe uma quantidade de dias maior que zero.");
        }
        diaAtual = diaAtual + dias;
    }

    public int getDiaAtual() {
        return diaAtual;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public ArrayList<Membro> getMembros() {
        return membros;
    }

    // ---------- buscas internas ----------

    private Livro buscarLivro(String isbn) {
        for (Livro livro : livros) {
            if (livro.getIsbn().equals(isbn)) {
                return livro;
            }
        }
        return null;
    }

    private Membro buscarMembro(String matricula) {
        for (Membro membro : membros) {
            if (membro.getMatricula().equals(matricula)) {
                return membro;
            }
        }
        return null;
    }

    private Exemplar buscarExemplar(String codigoPatrimonio) {
        for (Livro livro : livros) {
            for (Exemplar exemplar : livro.getExemplares()) {
                if (exemplar.getCodigoPatrimonio().equals(codigoPatrimonio)) {
                    return exemplar;
                }
            }
        }
        return null;
    }

    private Emprestimo buscarEmprestimoAtivo(Exemplar exemplar) {
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getExemplar() == exemplar) {
                return e;
            }
        }
        return null;
    }
}
