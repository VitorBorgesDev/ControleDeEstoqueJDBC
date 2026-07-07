package Repository.MainTeste;

import Model.Produto;
import Repository.ProdutoRepository;

import java.util.List;

public class TesteRepository {
    public static void main(String[] args) {
        ProdutoRepository repository = new ProdutoRepository();
        List<Produto> produtos = repository.listarTodos();
        produtos.forEach(System.out::println);


    }
}
