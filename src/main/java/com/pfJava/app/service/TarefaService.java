package com.pfJava.app.service;

import com.pfJava.app.entity.Tarefa;
import com.pfJava.app.repository.TarefaRepository;
import com.pfJava.app.entity.CreateTarefaDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TarefaService {
  @Autowired
  TarefaRepository tarefaRepository;

  public List<Tarefa> listTarefas() {
    return tarefaRepository.findAllByDeletedFalse();
  }

  public Tarefa getTarefa(Long id) {
    return tarefaRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Tarefa not found"));
  }

  public void deleteTarefa(Long id) {
    Tarefa tarefa = tarefaRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Tarefa not found"));
    tarefa.setDeleted(true);
    tarefaRepository.save(tarefa);
  }

  public Tarefa createTarefa(CreateTarefaDTO createTarefaDTO, String email) {
    Tarefa tarefa = createTarefaDTO.toTarefa();
    tarefa.setEmail(email);
    tarefaRepository.save(tarefa);
    return tarefa;
  }
}

