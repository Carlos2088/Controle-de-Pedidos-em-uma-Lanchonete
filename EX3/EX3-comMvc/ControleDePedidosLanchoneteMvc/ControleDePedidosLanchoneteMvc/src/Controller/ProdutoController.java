package Controller;

import Model.Produto;
import Repository.ProdutoRepository;

public class ProdutoController {
    private ProdutoRepository repo = new ProdutoRepository();

    public Produto cadastrar(String nome, String descricao, double preco) {
        Produto p = new Produto(nome, descricao, preco);
        repo.salvar(p);
        return p;
    }
}
