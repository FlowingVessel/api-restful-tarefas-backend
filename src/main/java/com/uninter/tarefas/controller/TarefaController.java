package com.uninter.tarefas.controller;

import com.uninter.tarefas.model.Tarefa;
import com.uninter.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired //
    private TarefaRepository repository;

    // Criar uma tarefa
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa novaTarefa) {
        return repository.save(novaTarefa);
    }

    // Consultar todas as tarefas
    @GetMapping
    public List<Tarefa> consultarTodas() {
        return repository.findAll();
    }

    // Consultar uma tarefa específica pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> consultarPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = repository.findById(id);

        return tarefa.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Atualizar uma tarefa existente
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        tarefaAtualizada.setId(id);
        
        Tarefa resultado = repository.save(tarefaAtualizada);
        return ResponseEntity.ok(resultado);
    }

    // Remover uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerTarefa(@PathVariable Long id) {
        
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        repository.deleteById(id);
        return ResponseEntity.noContent().build(); 
    }
}