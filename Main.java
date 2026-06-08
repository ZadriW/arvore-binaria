import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in, StandardCharsets.UTF_8);

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        AgendaTelefonica agenda = new AgendaTelefonica();

        while (true) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1"  -> opInserir(agenda);
                case "2"  -> opBuscar(agenda);
                case "3"  -> opRemover(agenda);
                case "4"  -> opListarEmOrdem(agenda);
                case "5"  -> opListarPreOrdem(agenda);
                case "6"  -> opListarPosOrdem(agenda);
                case "7"  -> opPrimeiro(agenda);
                case "8"  -> opUltimo(agenda);
                case "9"  -> opQuantidade(agenda);
                case "10" -> opAltura(agenda);
                case "11" -> {
                    System.out.println("\nSistema encerrado. Até logo!");
                    return;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

            pausar();
        }
    }

    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("     AGENDA TELEFÔNICA — BST");
        System.out.println("=".repeat(40));
        System.out.println(" 1. Inserir contato");
        System.out.println(" 2. Buscar contato");
        System.out.println(" 3. Remover contato");
        System.out.println(" 4. Exibir contatos em ordem alfabética");
        System.out.println(" 5. Exibir contatos em pré-ordem");
        System.out.println(" 6. Exibir contatos em pós-ordem");
        System.out.println(" 7. Mostrar primeiro contato alfabeticamente");
        System.out.println(" 8. Mostrar último contato alfabeticamente");
        System.out.println(" 9. Mostrar quantidade de contatos");
        System.out.println("10. Mostrar altura da árvore");
        System.out.println("11. Encerrar sistema");
        System.out.println("=".repeat(40));
        System.out.print("Escolha uma opção: ");
    }

    private static void pausar() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    private static void exibirContato(NoContato c) {
        System.out.println("  Nome    : " + c.nome);
        System.out.println("  Telefone: " + c.telefone);
        System.out.println("  E-mail  : " + c.email);
        System.out.println("  Cidade  : " + c.cidade);
    }

    private static void exibirLista(List<NoContato> contatos) {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }
        String fmt = "%-28s %-16s %-28s %s%n";
        System.out.println();
        System.out.printf(fmt, "Nome", "Telefone", "E-mail", "Cidade");
        System.out.println("-".repeat(84));
        for (NoContato c : contatos) {
            System.out.printf(fmt, c.nome, c.telefone, c.email, c.cidade);
        }
    }

    private static void opInserir(AgendaTelefonica agenda) {
        System.out.println("\n--- Inserir Contato ---");
        System.out.print("Nome    : "); String nome     = scanner.nextLine().trim();
        System.out.print("Telefone: "); String telefone = scanner.nextLine().trim();
        System.out.print("E-mail  : "); String email    = scanner.nextLine().trim();
        System.out.print("Cidade  : "); String cidade   = scanner.nextLine().trim();

        Resultado r = agenda.cadastrar(nome, telefone, email, cidade);
        System.out.println("\n" + r.mensagem);
    }

    private static void opBuscar(AgendaTelefonica agenda) {
        System.out.println("\n--- Buscar Contato ---");
        System.out.println("Dica: informe o primeiro nome para listar todas as correspondências,");
        System.out.println("      ou o nome completo para busca exata.");
        System.out.print("Nome: ");
        String termo = scanner.nextLine().trim();

        if (termo.isEmpty()) {
            System.out.println("\nInforme um nome para buscar.");
            return;
        }

        List<NoContato> contatos = agenda.buscar(termo);

        if (contatos.isEmpty()) {
            System.out.println("\nNenhum contato encontrado para '" + termo + "'.");
            return;
        }

        if (contatos.size() == 1) {
            System.out.println("\nContato encontrado:");
            exibirContato(contatos.get(0));
            return;
        }

        String primeiroNome = termo.split("\\s+")[0];
        System.out.println("\n" + contatos.size()
                + " contato(s) encontrado(s) com o primeiro nome '" + primeiroNome + "':");
        exibirLista(contatos);
    }

    private static void opRemover(AgendaTelefonica agenda) {
        System.out.println("\n--- Remover Contato ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        Resultado r = agenda.remover(nome);
        System.out.println("\n" + r.mensagem);
    }

    private static void opListarEmOrdem(AgendaTelefonica agenda) {
        System.out.println("\n--- Contatos em Ordem Alfabética (in-order) ---");
        exibirLista(agenda.listarEmOrdem());
    }

    private static void opListarPreOrdem(AgendaTelefonica agenda) {
        System.out.println("\n--- Contatos em Pré-Ordem (raiz → esquerda → direita) ---");
        exibirLista(agenda.listarPreOrdem());
    }

    private static void opListarPosOrdem(AgendaTelefonica agenda) {
        System.out.println("\n--- Contatos em Pós-Ordem (esquerda → direita → raiz) ---");
        exibirLista(agenda.listarPosOrdem());
    }

    private static void opPrimeiro(AgendaTelefonica agenda) {
        System.out.println("\n--- Primeiro Contato Alfabeticamente ---");
        NoContato c = agenda.primeiro();
        if (c == null) System.out.println("Nenhum contato cadastrado.");
        else           exibirContato(c);
    }

    private static void opUltimo(AgendaTelefonica agenda) {
        System.out.println("\n--- Último Contato Alfabeticamente ---");
        NoContato c = agenda.ultimo();
        if (c == null) System.out.println("Nenhum contato cadastrado.");
        else           exibirContato(c);
    }

    private static void opQuantidade(AgendaTelefonica agenda) {
        System.out.println("\nQuantidade de contatos: " + agenda.quantidade());
    }

    private static void opAltura(AgendaTelefonica agenda) {
        int h = agenda.altura();
        if (h == -1) System.out.println("\nA árvore está vazia (altura: -1).");
        else         System.out.println("\nAltura da árvore: " + h);
    }
}
