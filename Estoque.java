import java.util.Scanner;

public class Estoque {

    static String[] nomes       = new String[100];
    static int[]    quantidades = new int[100];
    static double[] precos      = new double[100];
    static String[] categorias  = new String[100];
    static int[]    qtdMinima   = new int[100];
    static int total = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=============================");
            System.out.println("  CONTROLE DE ESTOQUE");
            System.out.println("=============================");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Filtrar por categoria");
            System.out.println("4 - Ordenar por nome");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Atualizar preco");
            System.out.println("7 - Subtotal por categoria");
            System.out.println("0 - Sair");
            System.out.println("=============================");
            System.out.print("Opcao: ");
            opcao = Integer.parseInt(sc.nextLine().trim());

            if      (opcao == 1) cadastrar();
            else if (opcao == 2) listar();
            else if (opcao == 3) filtrar();
            else if (opcao == 4) ordenar();
            else if (opcao == 5) remover();
            else if (opcao == 6) atualizarPreco();
            else if (opcao == 7) subtotalPorCategoria();
            else if (opcao == 0) System.out.println("Saindo...");
            else System.out.println("Opcao invalida!");

        } while (opcao != 0);
    }

    static double lerDouble() {
        String s = sc.nextLine().trim().replace(",", ".");
        return Double.parseDouble(s);
    }

    static int lerInt() {
        return Integer.parseInt(sc.nextLine().trim());
    }

    // 1 - CADASTRAR
    static void cadastrar() {
        System.out.println("\n--- CADASTRAR ---");
        System.out.print("Nome: ");
        nomes[total] = sc.nextLine().trim();
        System.out.print("Quantidade em estoque: ");
        quantidades[total] = lerInt();
        System.out.print("Preco unitario: ");
        precos[total] = lerDouble();
        System.out.print("Categoria: ");
        categorias[total] = sc.nextLine().trim();
        System.out.print("Quantidade minima: ");
        qtdMinima[total] = lerInt();
        total++;
        System.out.println("Produto cadastrado!");
    }

    // 2 - LISTAR
    static void listar() {
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        if (total == 0) { System.out.println("Nenhum produto cadastrado."); return; }
        for (int i = 0; i < total; i++) {
            System.out.println((i+1) + ". " + nomes[i]
                + " | Categoria: " + categorias[i]
                + " | Qtd: " + quantidades[i]
                + " | Minimo: " + qtdMinima[i]
                + " | Preco: R$ " + String.format("%.2f", precos[i]));
            if (quantidades[i] <= qtdMinima[i])
                System.out.println("   *** ESTOQUE ABAIXO DO MINIMO! ***");
        }
    }

    // 3 - FILTRAR
    static void filtrar() {
        System.out.println("\n--- FILTRAR POR CATEGORIA ---");
        System.out.print("Categoria: ");
        String cat = sc.nextLine().trim();
        boolean achou = false;
        for (int i = 0; i < total; i++) {
            if (categorias[i].equalsIgnoreCase(cat)) {
                System.out.println(nomes[i] + " | Qtd: " + quantidades[i] + " | Preco: R$ " + String.format("%.2f", precos[i]));
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhum produto nessa categoria.");
    }

    // 4 - ORDENAR
    static void ordenar() {
        for (int i = 0; i < total - 1; i++) {
            for (int j = 0; j < total - 1 - i; j++) {
                if (nomes[j].compareToIgnoreCase(nomes[j+1]) > 0) {
                    String tmpS;  int tmpI;  double tmpD;
                    tmpS = nomes[j];       nomes[j] = nomes[j+1];             nomes[j+1] = tmpS;
                    tmpI = quantidades[j]; quantidades[j] = quantidades[j+1]; quantidades[j+1] = tmpI;
                    tmpD = precos[j];      precos[j] = precos[j+1];           precos[j+1] = tmpD;
                    tmpS = categorias[j];  categorias[j] = categorias[j+1];   categorias[j+1] = tmpS;
                    tmpI = qtdMinima[j];   qtdMinima[j] = qtdMinima[j+1];     qtdMinima[j+1] = tmpI;
                }
            }
        }
        System.out.println("Ordenado por nome!");
        listar();
    }

    // 5 - REMOVER
    static void remover() {
        listar();
        if (total == 0) return;
        System.out.print("Numero do produto a remover: ");
        int idx = lerInt() - 1;
        if (idx < 0 || idx >= total) { System.out.println("Numero invalido!"); return; }
        System.out.println("Removido: " + nomes[idx]);
        for (int i = idx; i < total - 1; i++) {
            nomes[i] = nomes[i+1];
            quantidades[i] = quantidades[i+1];
            precos[i] = precos[i+1];
            categorias[i] = categorias[i+1];
            qtdMinima[i] = qtdMinima[i+1];
        }
        total--;
    }

    // 6 - ATUALIZAR PRECO
    static void atualizarPreco() {
        listar();
        if (total == 0) return;
        System.out.print("Numero do produto: ");
        int idx = lerInt() - 1;
        if (idx < 0 || idx >= total) { System.out.println("Numero invalido!"); return; }
        System.out.println("Preco atual: R$ " + String.format("%.2f", precos[idx]));
        System.out.print("Novo preco: ");
        precos[idx] = lerDouble();
        System.out.println("Preco atualizado!");
    }

    // 7 - SUBTOTAL POR CATEGORIA
    static void subtotalPorCategoria() {
        System.out.println("\n--- SUBTOTAL POR CATEGORIA ---");
        if (total == 0) { System.out.println("Nenhum produto cadastrado."); return; }

        String[] cats = new String[100];
        int numCats = 0;
        for (int i = 0; i < total; i++) {
            boolean jaExiste = false;
            for (int j = 0; j < numCats; j++)
                if (cats[j].equalsIgnoreCase(categorias[i])) { jaExiste = true; break; }
            if (!jaExiste) cats[numCats++] = categorias[i];
        }

        double totalGeral = 0;
        for (int c = 0; c < numCats; c++) {
            System.out.println("\nCategoria: " + cats[c].toUpperCase());
            double subtotal = 0;
            for (int i = 0; i < total; i++) {
                if (categorias[i].equalsIgnoreCase(cats[c])) {
                    double sub = quantidades[i] * precos[i];
                    System.out.println("  " + nomes[i] + " | Qtd: " + quantidades[i]
                        + " | Preco: R$ " + String.format("%.2f", precos[i])
                        + " | Subtotal: R$ " + String.format("%.2f", sub));
                    subtotal += sub;
                }
            }
            System.out.println("  Subtotal " + cats[c] + ": R$ " + String.format("%.2f", subtotal));
            totalGeral += subtotal;
        }
        System.out.println("\nTOTAL GERAL: R$ " + String.format("%.2f", totalGeral));
    }
}
