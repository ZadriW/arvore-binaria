import java.util.ArrayList;
import java.util.List;

public class ArvoreBST {

    private NoContato raiz;

    public ArvoreBST() {
        this.raiz = null;
    }

    private static String normalizar(String nome) {
        return nome.trim().toLowerCase();
    }

    private static String primeiroNome(String nome) {
        String[] partes = normalizar(nome).split("\\s+");
        return (partes.length > 0) ? partes[0] : "";
    }

    public boolean inserir(String nome, String telefone, String email, String cidade) {
        if (buscar(nome) != null) return false;
        raiz = inserirRec(raiz, nome, telefone, email, cidade);
        return true;
    }

    private NoContato inserirRec(NoContato no, String nome, String telefone,
                                  String email, String cidade) {
        if (no == null) return new NoContato(nome, telefone, email, cidade);

        int cmp = normalizar(nome).compareTo(normalizar(no.nome));
        if (cmp < 0)
            no.esquerda = inserirRec(no.esquerda, nome, telefone, email, cidade);
        else
            no.direita  = inserirRec(no.direita,  nome, telefone, email, cidade);

        return no;
    }

    public NoContato buscar(String nome) {
        return buscarRec(raiz, nome);
    }

    private NoContato buscarRec(NoContato no, String nome) {
        if (no == null) return null;

        int cmp = normalizar(nome).compareTo(normalizar(no.nome));
        if (cmp == 0) return no;
        if (cmp < 0)  return buscarRec(no.esquerda, nome);
        return            buscarRec(no.direita,  nome);
    }

    public List<NoContato> buscarPorPrimeiroNome(String primeiroNome) {
        String termo = normalizar(primeiroNome);
        List<NoContato> resultado = new ArrayList<>();
        if (termo.isEmpty()) return resultado;
        buscarPrimeiroNomeRec(raiz, termo, resultado);
        return resultado;
    }

    private void buscarPrimeiroNomeRec(NoContato no, String termo,
                                        List<NoContato> resultado) {
        if (no == null) return;
        buscarPrimeiroNomeRec(no.esquerda, termo, resultado);
        if (primeiroNome(no.nome).equals(termo)) resultado.add(no);
        buscarPrimeiroNomeRec(no.direita,  termo, resultado);
    }

    public boolean remover(String nome) {
        if (buscar(nome) == null) return false;
        raiz = removerRec(raiz, nome);
        return true;
    }

    private NoContato removerRec(NoContato no, String nome) {
        if (no == null) return null;

        int cmp = normalizar(nome).compareTo(normalizar(no.nome));

        if (cmp < 0) {
            no.esquerda = removerRec(no.esquerda, nome);
        } else if (cmp > 0) {
            no.direita  = removerRec(no.direita,  nome);
        } else {
            if (no.esquerda == null) return no.direita;
            if (no.direita  == null) return no.esquerda;

            NoContato sucessor = minimo(no.direita);
            no.nome     = sucessor.nome;
            no.telefone = sucessor.telefone;
            no.email    = sucessor.email;
            no.cidade   = sucessor.cidade;
            no.direita  = removerRec(no.direita, sucessor.nome);
        }
        return no;
    }

    private NoContato minimo(NoContato no) {
        while (no.esquerda != null) no = no.esquerda;
        return no;
    }

    private NoContato maximo(NoContato no) {
        while (no.direita != null) no = no.direita;
        return no;
    }

    public NoContato primeiro() {
        if (raiz == null) return null;
        return minimo(raiz);
    }

    public NoContato ultimo() {
        if (raiz == null) return null;
        return maximo(raiz);
    }

    public List<NoContato> listarInOrder() {
        List<NoContato> lista = new ArrayList<>();
        inOrderRec(raiz, lista);
        return lista;
    }

    private void inOrderRec(NoContato no, List<NoContato> lista) {
        if (no == null) return;
        inOrderRec(no.esquerda, lista);
        lista.add(no);
        inOrderRec(no.direita, lista);
    }

    public List<NoContato> listarPreOrder() {
        List<NoContato> lista = new ArrayList<>();
        preOrderRec(raiz, lista);
        return lista;
    }

    private void preOrderRec(NoContato no, List<NoContato> lista) {
        if (no == null) return;
        lista.add(no);
        preOrderRec(no.esquerda, lista);
        preOrderRec(no.direita,  lista);
    }

    public List<NoContato> listarPosOrder() {
        List<NoContato> lista = new ArrayList<>();
        posOrderRec(raiz, lista);
        return lista;
    }

    private void posOrderRec(NoContato no, List<NoContato> lista) {
        if (no == null) return;
        posOrderRec(no.esquerda, lista);
        posOrderRec(no.direita,  lista);
        lista.add(no);
    }

    public int contar() {
        return contarRec(raiz);
    }

    private int contarRec(NoContato no) {
        if (no == null) return 0;
        return 1 + contarRec(no.esquerda) + contarRec(no.direita);
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NoContato no) {
        if (no == null) return -1;
        return 1 + Math.max(alturaRec(no.esquerda), alturaRec(no.direita));
    }

    public void limpar() {
        raiz = null;
    }
}
