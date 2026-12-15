public abstract class Membro {

    private String nome;
    private String matricula;
    private int emprestimosAtivos;
    private double multaPendente;

    public Membro(String nome, String matricula) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome nao pode ser vazio.");
        }
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("A matricula nao pode ser vazia.");
        }
        this.nome = nome;
        this.matricula = matricula;
        this.emprestimosAtivos = 0;
        this.multaPendente = 0;
    }

    // cada subclasse (Aluno, Professor, Funcionario) informa o seu tipo
    public abstract String getTipo();

    // regras de referencia da especificacao (iguais para todos os tipos, suposicoes S2 e S3)
    public int getLimiteEmprestimos() {
        return Biblioteca.LIMITE_EMPRESTIMOS;
    }

    public int getPrazoDias() {
        return Biblioteca.PRAZO_PADRAO_DIAS;
    }

    public boolean podeEmprestar() {
        return emprestimosAtivos < getLimiteEmprestimos();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public double getMultaPendente() {
        return multaPendente;
    }

    public void registrarEmprestimo() {
        emprestimosAtivos++;
    }

    public void registrarDevolucao() {
        emprestimosAtivos--;
    }

    public void adicionarMulta(double valor) {
        multaPendente = multaPendente + valor;
    }

    @Override
    public String toString() {
        return getTipo() + " " + nome + " (matricula " + matricula + ")";
    }
}
