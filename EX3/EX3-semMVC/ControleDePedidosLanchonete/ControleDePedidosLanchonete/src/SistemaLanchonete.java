import java.util.ArrayList;
import java.util.List;

public class SistemaLanchonete {
    private List<Produto> produtos = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();

    public void cadastrarProduto(Produto p) {
        produtos.add(p);
        System.out.println("Produto cadastrado: " + p);
    }

    public Pedido criarPedido(String data) {
        Pedido p = new Pedido(data);
        pedidos.add(p);
        System.out.println("Pedido criado: " + p);
        return p;
    }

    public void adicionarItem(Pedido pedido, Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        pedido.adicionarItem(item);
        System.out.println("Item adicionado: " + item);
    }

    public void finalizarPedido(Pedido pedido) {
        pedido.finalizar();
        System.out.println("Pedido finalizado: " + pedido);
    }

    public void consultarPedidosPorData(String data) {
        System.out.println("\n--- Pedidos do dia " + data + " ---");
        double faturamento = 0;
        for (Pedido p : pedidos) {
            if (p.getData().equals(data)) {
                System.out.println(p);
                faturamento += p.calcularTotal();
            }
        }
        System.out.printf("Faturamento do dia: R$%.2f%n", faturamento);
    }
}
