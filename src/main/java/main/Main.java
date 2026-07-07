package main;

import Model.Produto;
import Repository.ProdutoRepository;
import Services.ProdutoService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    static void main(String[] args) {
        ProdutoService produtoService = new ProdutoService();


        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto(0, "Smartphone 128GB", new BigDecimal("1200.00"), 15, "Celular"));
        produtos.add(new Produto(0, "Smart TV 50 4K", new BigDecimal("2500.00"), 5, "Áudio e Vídeo"));
        produtos.add(new Produto(0, "Fone de Ouvido Bluetooth", new BigDecimal("150.00"), 42, "Áudio e Vídeo"));
        produtos.add(new Produto(0, "Smart Speaker com Alexa", new BigDecimal("2500.00"), 42, "Áudio e Vídeo"));
        produtos.add(new Produto(0, "Smartwatch Esportivo", new BigDecimal("2500.00"), 42, "Áudio e Vídeo"));


        for (Produto produto : produtos) {
            try {
                produtoService.salvarProduto(produto);
                System.out.println("Produto: " + produto.getNome());

            } catch (SQLException e) {
                System.out.println("Erro ao salvar: " + produto.getNome() + ": " + e.getMessage());
            }
        }


        System.out.println("\n----Listando todos os produtos----");
        List<Produto> listar = produtoService.listarProdutos();
        for (Produto p : listar) {
            System.out.println(p);

        }


        System.out.println("\n----Buscando produto por ID 12----");
        Optional<Produto> produtoEncontrado = produtoService.buscarProdutoPorId(12);
        if (produtoEncontrado.isPresent()) {
            System.out.println("✅ Produto encontrado:");
            System.out.println(produtoEncontrado.get());

        } else {
            System.out.println("Produto não encontrado");
        }


        System.out.println("\n----Atualizar produto----");
        Optional<Produto> produtoAtualizado = produtoService.buscarProdutoPorId(1);
        if (produtoAtualizado.isPresent()) {
            Produto produto = produtoAtualizado.get();
            produto.setPreco(new BigDecimal("399.00"));

            produtoService.atualizarPreco(produto);
            System.out.println("Preço atualizado para: " + produto.getPreco());

        }

        System.out.println("\n----Deletar produto----");
        Optional<Produto> produtoDeletado = produtoService.buscarProdutoPorId(2);
        if (produtoDeletado.isPresent()) {
            produtoService.excluirProduto(produtoDeletado.get());
            System.out.println("Produto deletado: " + produtoDeletado.get().getNome() + "com sucesso!");


        }


    }

}
