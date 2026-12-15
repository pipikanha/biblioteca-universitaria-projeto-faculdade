// Excecao usada quando uma regra de negocio da biblioteca e violada
public class BibliotecaException extends Exception {

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
