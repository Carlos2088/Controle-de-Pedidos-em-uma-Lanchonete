package Repository;

import Model.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {
    private List<Pedido> pedidos = new ArrayList<>();

    public void salvar(Pedido p) { pedidos.add(p); }
    public List<Pedido> listarTodos() { return pedidos; }

    public List<Pedido> buscarPorData(String data) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getData().equals(data)) resultado.add(p);
        }
        return resultado;
    }
}
