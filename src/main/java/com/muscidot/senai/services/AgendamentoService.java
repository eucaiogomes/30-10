package com.muscidot.senai.services;

import com.muscidot.senai.models.*;
import com.muscidot.senai.repository.*;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ProdutoRepository produtoRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, ProdutoRepository produtoRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.produtoRepository = produtoRepository;
    }

    // 🔹 Criar um novo agendamento
    public Agendamento agendar(Long produtoId, Agendamento novoAgendamento) {
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        if (!produto.isDisponivel()) {
            throw new RuntimeException("Produto não está disponível para agendamento.");
        }

        if (novoAgendamento.getDataHora().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Não é possível agendar uma data/hora no passado.");
        }

        produto.setDisponivel(false);
        produtoRepository.save(produto);

        novoAgendamento.setProduto(produto);
        novoAgendamento.setStatus("AGENDADO");
        novoAgendamento.setDataCriacao(LocalDateTime.now());

        return agendamentoRepository.save(novoAgendamento);
    }

    // 🔹 Cancelar (atualiza o status, não deleta)
    public Agendamento cancelar(Long agendamentoId) {
        Agendamento agendamento = agendamentoRepository.findById(agendamentoId)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));

        if (agendamento.getStatus().equals("CANCELADO")) {
            throw new RuntimeException("Este agendamento já foi cancelado.");
        }

        Produto produto = agendamento.getProduto();

        // Libera o produto novamente
        produto.setDisponivel(true);
        produtoRepository.save(produto);

        // Atualiza o agendamento
        agendamento.setStatus("CANCELADO");
        agendamento.setDataCancelamento(LocalDateTime.now());

        return agendamentoRepository.save(agendamento);
    }

    // 🔹 Atualizar agendamento (por exemplo, mudar data ou cliente)
    public Agendamento atualizar(Long id, Agendamento dadosAtualizados) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));

        if (agendamento.getStatus().equals("CANCELADO")) {
            throw new RuntimeException("Não é possível atualizar um agendamento cancelado.");
        }

        agendamento.setCliente(dadosAtualizados.getCliente());
        agendamento.setDataHora(dadosAtualizados.getDataHora());

        return agendamentoRepository.save(agendamento);
    }

    // 🔹 Buscar por ID
    public Agendamento buscarPorId(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
    }

    // 🔹 Listar todos
    public List<Agendamento> listarTodos() {
        return agendamentoRepository.findAll();
    }
}
