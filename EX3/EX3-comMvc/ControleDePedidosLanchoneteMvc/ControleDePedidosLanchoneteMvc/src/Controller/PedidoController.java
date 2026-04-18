package Controller;

import Model.ItemPedido;
import Model.Pedido;
import Model.Produto;
import Repository.PedidoRepository;
import java.util.List;

public class PedidoController {
    private PedidoRepository repo = new PedidoRepository();

    public Pedido criar(String data) {
        Pedido p = new Pedido(data);
        repo.salvar(p);
        return p;
    }

    public void adicionarItem(Pedido pedido, Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        pedido.adicionarItem(item);
    }

    public void finalizar(Pedido pedido) {
        pedido.finalizar();
    }

    public List<Pedido> consultarPorData(String data) {
        return repo.buscarPorData(data);
    }

    public double calcularFaturamentoDoDia(String data) {
        double total = 0;
        for (Pedido p : repo.buscarPorData(data)) {
            total += p.calcularTotal();
        }
        return total;
    }
}
