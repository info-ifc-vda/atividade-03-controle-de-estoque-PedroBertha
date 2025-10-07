import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Produto {
    // Atributos privados
    private int codigo;
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private int estoqueMinimo;

    // Construtor
    public Produto(int codigo, String nome, double preco, int quantidadeEstoque, int estoqueMinimo) {
        this.codigo = codigo;
        this.nome = nome;
        setPreco(preco);
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
    }

    // Métodos públicos
    public void vender(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade deve ser maior que zero.");
            return;
        }
        if (quantidade > quantidadeEstoque) {
            System.out.println("Erro: não há estoque suficiente para essa venda.");
            return;
        }
        quantidadeEstoque -= quantidade;
        System.out.println("Venda realizada com sucesso!");
        if (verificarEstoqueBaixo()) {
            System.out.println("⚠️ Atenção: o estoque está abaixo do mínimo!");
        }
    }

    public void repor(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("A quantidade para repor deve ser maior que zero.");
            return;
        }
        quantidadeEstoque += quantidade;
        System.out.println("Reposição realizada com sucesso!");
    }

    public void aplicarDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Percentual de desconto inválido. Use um valor entre 0 e 100.");
            return;
        }
        double novoPreco = preco * (1 - percentual / 100.0);
        if (novoPreco < 0) {
            System.out.println("Erro: o preço não pode ficar negativo.");
            return;
        }
        preco = novoPreco;
        System.out.println("Desconto aplicado com sucesso!");
    }

    // Método privado
    private boolean verificarEstoqueBaixo() {
        return quantidadeEstoque < estoqueMinimo;
    }

    // Getters e Setters
    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public int getEstoqueMinimo() { return estoqueMinimo; }

    public void setPreco(double preco) {
        if (preco < 0) {
            System.out.println("O preço não pode ser negativo. Valor não alterado.");
            return;
        }
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Código: %d | Nome: %s | Preço: R$ %.2f | Estoque: %d | Estoque mínimo: %d",
                codigo, nome, preco, quantidadeEstoque, estoqueMinimo);
    }

    // ----------------------------
    // MÉTODO MAIN — gerenciador de múltiplos produtos
    // ----------------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Produto> produtos = new ArrayList<>();

        int opc;
        do {
            System.out.println("\n=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Vender produto");
            System.out.println("3 - Repor produto");
            System.out.println("4 - Aplicar desconto");
            System.out.println("5 - Mostrar informações de um produto");
            System.out.println("6 - Listar todos os produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opc = lerInt(sc);

            switch (opc) {
                case 1:
                    cadastrarProduto(sc, produtos);
                    break;
                case 2:
                    operarProduto(sc, produtos, "vender");
                    break;
                case 3:
                    operarProduto(sc, produtos, "repor");
                    break;
                case 4:
                    operarProduto(sc, produtos, "desconto");
                    break;
                case 5:
                    mostrarProduto(sc, produtos);
                    break;
                case 6:
                    listarProdutos(produtos);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opc != 0);

        sc.close();
    }

    // ---------- Helpers do menu ----------

    private static void cadastrarProduto(Scanner sc, List<Produto> produtos) {
        System.out.println("\n--- Cadastrar Produto ---");
        System.out.print("Código (inteiro): ");
        int codigo = lerInt(sc);

        if (buscarPorCodigo(produtos, codigo) != null) {
            System.out.println("Já existe um produto cadastrado com esse código. Cadastro cancelado.");
            return;
        }

        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();

        System.out.print("Preço (ex: 12.50): ");
        double preco = lerDouble(sc);

        System.out.print("Quantidade em estoque (inteiro): ");
        int qtd = lerInt(sc);

        System.out.print("Estoque mínimo (inteiro): ");
        int minimo = lerInt(sc);

        produtos.add(new Produto(codigo, nome, preco, qtd, minimo));
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void operarProduto(Scanner sc, List<Produto> produtos, String acao) {
        System.out.printf("\n--- %s produto ---\n", acao.equals("desconto") ? "Aplicar desconto em" : acao.substring(0,1).toUpperCase() + acao.substring(1) + " ");
        System.out.print("Informe o código do produto: ");
        int codigo = lerInt(sc);

        Produto p = buscarPorCodigo(produtos, codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        switch (acao) {
            case "vender":
                System.out.print("Quantidade a vender: ");
                int qv = lerInt(sc);
                p.vender(qv);
                break;
            case "repor":
                System.out.print("Quantidade a repor: ");
                int qr = lerInt(sc);
                p.repor(qr);
                break;
            case "desconto":
                System.out.print("Percentual de desconto (0-100): ");
                double perc = lerDouble(sc);
                p.aplicarDesconto(perc);
                break;
            default:
                System.out.println("Ação desconhecida.");
        }
    }

    private static void mostrarProduto(Scanner sc, List<Produto> produtos) {
        System.out.print("\nInforme o código do produto: ");
        int codigo = lerInt(sc);
        Produto p = buscarPorCodigo(produtos, codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("\n--- Dados do Produto ---");
            System.out.println(p);
        }
    }

    private static void listarProdutos(List<Produto> produtos) {
        System.out.println("\n--- Lista de Produtos ---");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    private static Produto buscarPorCodigo(List<Produto> produtos, int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    // ---------- Leitura segura ----------
    private static int lerInt(Scanner sc) {
        while (true) {
            String linha = sc.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }

    private static double lerDouble(Scanner sc) {
        while (true) {
            String linha = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número (ex: 12.50): ");
            }
        }
    }
}
