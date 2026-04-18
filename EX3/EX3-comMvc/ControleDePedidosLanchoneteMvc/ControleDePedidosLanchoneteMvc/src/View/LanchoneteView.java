package View;

import Model.Pedido;
import java.util.List;

public class LanchoneteView {

    public void exibirPedido(Pedido p) {
        System.out.println("Pedido: " + p);
    }

    public void exibirPedidosDoDia(String data, List<Pedido> pedidos, double faturamento) {
        System.out.println("\n--- Pedidos do dia " + data + " ---");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido encontrado.");
        } else {
            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        }
        System.out.printf("Faturamento do dia: R$%.2f%n", faturamento);
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void exibirErro(String mensagem) {
        System.out.println("Erro: " + mensagem);
    }
}
