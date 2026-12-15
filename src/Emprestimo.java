public class Emprestimo {

    private Exemplar exemplar;
    private Membro membro;
    private int diaRetirada;
    private int prazoDevolucao;
    private int diaDevolucao;
    private boolean ativo;
    private int diasAtraso;
    private double valorMulta;
    private boolean multaAplicada;

    public Emprestimo(Exemplar exemplar, Membro membro, int diaRetirada) {
        if (exemplar == null || membro == null) {
            throw new IllegalArgumentException("Emprestimo precisa de exemplar e membro.");
        }
        this.exemplar = exemplar;
        this.membro = membro;
        this.diaRetirada = diaRetirada;
        this.prazoDevolucao = diaRetirada + membro.getPrazoDias();
        this.diaDevolucao = -1;
        this.ativo = true;
        this.diasAtraso = 0;
        this.valorMulta = 0;
        this.multaAplicada = false;
    }

    // encerra o emprestimo e calcula o atraso (devolver no ultimo dia do prazo nao gera multa)
    public void encerrar(int diaDevolucao) {
        this.diaDevolucao = diaDevolucao;
        this.ativo = false;
        if (diaDevolucao > prazoDevolucao) {
            this.diasAtraso = diaDevolucao - prazoDevolucao;
            this.valorMulta = diasAtraso * Biblioteca.MULTA_POR_DIA;
        }
    }

    public void marcarMultaAplicada() {
        multaAplicada = true;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public Membro getMembro() {
        return membro;
    }

    public int getDiaRetirada() {
        return diaRetirada;
    }

    public int getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public int getDiaDevolucao() {
        return diaDevolucao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public boolean isMultaAplicada() {
        return multaAplicada;
    }

    @Override
    public String toString() {
        return exemplar.getCodigoPatrimonio() + " com " + membro.getNome()
                + " (retirada no dia " + diaRetirada + ", prazo ate o dia " + prazoDevolucao + ")";
    }
}
