package Services;

import Model.Produto;
import Repository.ProdutoRepository;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class ProdutoService {





    private ProdutoRepository produtoRepository = new ProdutoRepository();




    public List<Produto> listarProdutos() {
        return produtoRepository.listarTodos();
    }


    public void salvarProduto(Produto produto) throws SQLException {
        produtoRepository.salvar(produto);


    }


    public void atualizarPreco(Produto produto) {
        produtoRepository.atualizarPreco(produto.getId(), produto.getPreco());

    }


    public void excluirProduto(Produto produto) {
        produtoRepository.deletar(produto.getId());
    }


    public Optional<Produto> buscarProdutoPorId(Integer id) {
        return produtoRepository.buscarPorId(id);
    }


}
