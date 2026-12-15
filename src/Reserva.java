public class Reserva {

    private Livro livro;
    private Membro membro;
    private int diaReserva;

    public Reserva(Livro livro, Membro membro, int diaReserva) {
        if (livro == null || membro == null) {
            throw new IllegalArgumentException("Reserva precisa de livro e membro.");
        }
        this.livro = livro;
        this.membro = membro;
        this.diaReserva = diaReserva;
    }

    public Livro getLivro() {
        return livro;
    }

    public Membro getMembro() {
        return membro;
    }

    public int getDiaReserva() {
        return diaReserva;
    }

    @Override
    public String toString() {
        return "Reserva de '" + livro.getTitulo() + "' por " + membro.getNome() + " no dia " + diaReserva;
    }
}
