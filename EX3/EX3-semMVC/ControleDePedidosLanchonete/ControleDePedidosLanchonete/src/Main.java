public class Main {
    public static void main(String[] args) {
        SistemaLanchonete sistema = new SistemaLanchonete();

        // Cadastrar produtos
        Produto p1 = new Produto("X-Burguer", "Hamburguer com queijo", 18.0);
        Produto p2 = new Produto("Suco de Laranja", "Suco natural 300ml", 8.0);
        Produto p3 = new Produto("Batata Frita", "Porção grande", 12.0);

        sistema.cadastrarProduto(p1);
        sistema.cadastrarProduto(p2);
        sistema.cadastrarProduto(p3);
        System.out.println("\n");

        // Criar pedido e adicionar itens
        Pedido pedido1 = sistema.criarPedido("17/04/2026");
        sistema.adicionarItem(pedido1, p1, 2);
        sistema.adicionarItem(pedido1, p2, 1);
        sistema.finalizarPedido(pedido1);

        System.out.println("\n");

        Pedido pedido2 = sistema.criarPedido("17/04/2026");
        sistema.adicionarItem(pedido2, p3, 2);
        sistema.adicionarItem(pedido2, p2, 2);
        sistema.finalizarPedido(pedido2);

        sistema.consultarPedidosPorData("17/04/2026");


    }
}
