package com.pfJava.app.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.pfJava.app.entity.Tarefa;
import com.pfJava.app.entity.TarefaPrioridade;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateTarefaDTO {
  private String titulo;
  private String descricao;
  private TarefaPrioridade prioridade;

  public Tarefa toTarefa() {
    Tarefa tarefa = new Tarefa();
    tarefa.setTitulo(this.titulo);
    tarefa.setDescricao(this.descricao);
    tarefa.setPrioridade(this.prioridade);
    return tarefa;
  }
}
