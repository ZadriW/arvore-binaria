public class NoContato {

    String nome;
    String telefone;
    String email;
    String cidade;
    NoContato esquerda;
    NoContato direita;

    public NoContato(String nome, String telefone, String email, String cidade) {
        this.nome     = nome.trim();
        this.telefone = telefone.trim();
        this.email    = email.trim();
        this.cidade   = cidade.trim();
        this.esquerda = null;
        this.direita  = null;
    }

    @Override
    public String toString() {
        return "NoContato(nome=" + nome + ", telefone=" + telefone
             + ", email=" + email + ", cidade=" + cidade + ")";
    }
}
