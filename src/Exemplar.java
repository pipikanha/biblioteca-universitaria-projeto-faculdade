public class Exemplar {

    private String codigoPatrimonio;
    private String estadoConservacao;
    private Livro livro;
    private boolean disponivel;

    public Exemplar(String codigoPatrimonio, String estadoConservacao, Livro livro) {
        if (codigoPatrimonio == null || codigoPatrimonio.isBlank()) {
            throw new IllegalArgumentException("O codigo de patrimonio nao pode ser vazio.");
        }
        if (estadoConservacao == null || estadoConservacao.isBlank()) {
            throw new IllegalArgumentException("O estado de conservacao nao pode ser vazio.");
        }
        if (livro == null) {
            throw new IllegalArgumentException("O exemplar precisa estar ligado a um livro.");
        }
        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConservacao = estadoConservacao;
        this.livro = livro;
        this.disponivel = true;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public Livro getLivro() {
        return livro;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    @Override
    public String toString() {
        return "Exemplar " + codigoPatrimonio + " (" + livro.getTitulo() + ", estado: " + estadoConservacao + ")";
    }
}
