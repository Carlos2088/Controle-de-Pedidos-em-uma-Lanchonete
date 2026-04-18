import Controller.PedidoController;
import Controller.ProdutoController;
import Model.Pedido;
import Model.Produto;
import View.LanchoneteView;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProdutoController produtoCtrl = new ProdutoController();
        PedidoController pedidoCtrl = new PedidoController();
        LanchoneteView view = new LanchoneteView();

        // Cadastrar produtos
        Produto p1 = produtoCtrl.cadastrar("X-Burguer", "Hamburguer com queijo", 18.0);
        Produto p2 = produtoCtrl.cadastrar("Suco de Laranja", "Suco natural 300ml", 8.0);
        Produto p3 = produtoCtrl.cadastrar("Batata Frita", "Porção grande", 12.0);

        view.exibirMensagem("Cadastrado: " + p1);
        view.exibirMensagem("Cadastrado: " + p2);
        view.exibirMensagem("Cadastrado: " + p3);

        System.out.println("\n");

        // Criar pedido 1
        Pedido pedido1 = pedidoCtrl.criar("17/04/2026");
        pedidoCtrl.adicionarItem(pedido1, p1, 2);
        pedidoCtrl.adicionarItem(pedido1, p2, 1);
        pedidoCtrl.finalizar(pedido1);
        view.exibirPedido(pedido1);

        System.out.println("\n");

        Pedido pedido2 = pedidoCtrl.criar("17/04/2026");
        pedidoCtrl.adicionarItem(pedido2, p3, 2);
        pedidoCtrl.adicionarItem(pedido2, p2, 2);
        pedidoCtrl.finalizar(pedido2);
        view.exibirPedido(pedido2);

        // Consultar pedidos e faturamento do dia
        List<Pedido> pedidosDoDia = pedidoCtrl.consultarPorData("17/04/2026");
        double faturamento = pedidoCtrl.calcularFaturamentoDoDia("17/04/2026");
        view.exibirPedidosDoDia("17/04/2026", pedidosDoDia, faturamento);

    }
}
