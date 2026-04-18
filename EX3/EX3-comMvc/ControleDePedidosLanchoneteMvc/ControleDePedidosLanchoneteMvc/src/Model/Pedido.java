package Model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contador = 1;
    private int id;
    private String data;
    private List<ItemPedido> itens;
    private boolean finalizado;

    public Pedido(String data) {
        if (data == null || data.trim().isEmpty()) {
            throw new IllegalArgumentException("Data do pedido não pode ser vazia.");
        }
        this.id = contador++;
        this.data = data;
        this.itens = new ArrayList<>();
        this.finalizado = false;
    }

    public void adicionarItem(ItemPedido item) {
        if (finalizado) {
            throw new IllegalStateException("Pedido já finalizado, não é possível adicionar itens.");
        }
        itens.add(item);
    }

    public void finalizar() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("Pedido deve ter pelo menos um produto para ser finalizado.");
        }
        this.finalizado = true;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getId() { return id; }
    public String getData() { return data; }
    public List<ItemPedido> getItens() { return itens; }
    public boolean isFinalizado() { return finalizado; }

    @Override
    public String toString() {
        return "Pedido{id=" + id + ", data=" + data +
                ", itens=" + itens.size() + ", total=R$" + calcularTotal() +
                ", finalizado=" + finalizado + "}";
    }
}
