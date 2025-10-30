package com.muscidot.senai.services;

import com.muscidot.senai.models.Produto;
import com.muscidot.senai.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // 🔹 Listar todos os produtos
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // 🔹 Buscar produto por ID
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    // 🔹 Criar novo produto
    public Produto criar(Produto produto) {
        produto.setDisponivel(true); // por padrão, começa disponível
        return produtoRepository.save(produto);
    }

    // 🔹 Atualizar produto existente
    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto produto = buscarPorId(id);

        produto.setNome(produtoAtualizado.getNome());
        produto.setDescricao(produtoAtualizado.getDescricao());
        produto.setDisponivel(produtoAtualizado.isDisponivel());

        return produtoRepository.save(produto);
    }

    // 🔹 Deletar produto
    public void deletar(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado");
        }
        produtoRepository.deleteById(id);
    }
}
