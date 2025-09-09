package com.example.tarefas.controller;

import com.example.tarefas.dto.TarefaRequest;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // Criar
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody TarefaRequest body) {
        Tarefa t = new Tarefa(body.getNome(), body.getDataEntrega(), body.getResponsavel());
        Tarefa salvo = repository.save(t);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // Listar todas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody TarefaRequest body) {
        return repository.findById(id).map(existente -> {
            existente.setNome(body.getNome());
            existente.setDataEntrega(body.getDataEntrega());
            existente.setResponsavel(body.getResponsavel());
            Tarefa salvo = repository.save(existente);
            return ResponseEntity.ok(salvo);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Remover
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        return repository.findById(id).map(existente -> {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
