public class Main {
    public static void main(String[] args) {

        Estoque estoque = new Estoque();

        Produto mouse = new Produto("Mouse", 100.0, 10);
        Produto teclado = new Produto("Teclado", 200.0, 5);
        Produto monitor = new Produto("Monitor", 900.0, 3);

        estoque.adicionarProduto(mouse);
        estoque.adicionarProduto(teclado);
        estoque.adicionarProduto(monitor);

        System.out.println("=== ESTOQUE ===");

        estoque.listarProdutos();

        System.out.println();
        System.out.println("Valor total: R$ " + estoque.calcularValorTotal());
    }
}
