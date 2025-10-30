package com.muscidot.senai.controllers;

import com.muscidot.senai.models.Agendamento;
import com.muscidot.senai.services.AgendamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    // 🔹 Listar todos os agendamentos
    @GetMapping
    public List<Agendamento> listarTodos() {
        return agendamentoService.listarTodos();
    }

    // 🔹 Buscar agendamento por ID
    @GetMapping("/{id}")
    public Agendamento buscarPorId(@PathVariable Long id) {
        return agendamentoService.buscarPorId(id);
    }

    // 🔹 Criar um novo agendamento
    @PostMapping("/produto/{produtoId}")
    public Agendamento agendar(@PathVariable Long produtoId, @RequestBody Agendamento agendamento) {
        return agendamentoService.agendar(produtoId, agendamento);
    }

    // 🔹 Cancelar agendamento (atualiza status)
    @PutMapping("/cancelar/{id}")
    public Agendamento cancelar(@PathVariable Long id) {
        return agendamentoService.cancelar(id);
    }

    // 🔹 Atualizar agendamento (cliente ou data/hora)
    @PutMapping("/{id}")
    public Agendamento atualizar(@PathVariable Long id, @RequestBody Agendamento agendamento) {
        return agendamentoService.atualizar(id, agendamento);
    }
}
