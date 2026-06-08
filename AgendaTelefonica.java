import java.util.ArrayList;
import java.util.List;

public class AgendaTelefonica {

    private final ArvoreBST arvore;

    public AgendaTelefonica() {
        this.arvore = new ArvoreBST();
    }

    public Resultado cadastrar(String nome, String telefone, String email, String cidade) {
        nome     = nome.trim();
        telefone = telefone.trim();
        email    = email.trim();
        cidade   = cidade.trim();

        if (nome.isEmpty())     return new Resultado(false, "O nome não pode estar vazio.");
        if (telefone.isEmpty()) return new Resultado(false, "O telefone não pode estar vazio.");
        if (email.isEmpty())    return new Resultado(false, "O e-mail não pode estar vazio.");
        if (cidade.isEmpty())   return new Resultado(false, "A cidade não pode estar vazia.");

        if (arvore.buscar(nome) != null)
            return new Resultado(false, "Já existe um contato com o nome '" + nome + "'.");

        arvore.inserir(nome, telefone, email, cidade);
        return new Resultado(true, "Contato '" + nome + "' cadastrado com sucesso.");
    }

    public List<NoContato> buscar(String termo) {
        termo = termo.trim();
        if (termo.isEmpty()) return new ArrayList<>();

        String[] palavras = termo.split("\\s+");

        if (palavras.length > 1) {
            NoContato exato = arvore.buscar(termo);
            if (exato != null) {
                List<NoContato> lista = new ArrayList<>();
                lista.add(exato);
                return lista;
            }
        }

        return arvore.buscarPorPrimeiroNome(palavras[0]);
    }

    public Resultado remover(String nome) {
        nome = nome.trim();
        if (nome.isEmpty())
            return new Resultado(false, "Informe o nome do contato a remover.");
        if (!arvore.remover(nome))
            return new Resultado(false, "Contato '" + nome + "' não encontrado.");
        return new Resultado(true, "Contato '" + nome + "' removido com sucesso.");
    }

    public List<NoContato> listarEmOrdem()  { return arvore.listarInOrder();  }
    public List<NoContato> listarPreOrdem() { return arvore.listarPreOrder(); }
    public List<NoContato> listarPosOrdem() { return arvore.listarPosOrder(); }

    public NoContato primeiro() { return arvore.primeiro(); }
    public NoContato ultimo()   { return arvore.ultimo();   }

    public int quantidade() { return arvore.contar();  }
    public int altura()     { return arvore.altura();  }
}
