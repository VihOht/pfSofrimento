package com.pfJava.app.controller;

import com.pfJava.app.entity.Tarefa;
import com.pfJava.app.entity.CreateTarefaDTO;
import com.pfJava.app.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {
  private static final String NAMESPACE = "https://social-insper.com/";


  @Autowired
  TarefaService tarefaService;

  @GetMapping("")
  @ResponseStatus(HttpStatus.CREATED)
  public List<Tarefa> listTarefas() {
    return tarefaService.listTarefas();
  }

  @GetMapping("/{id}")
  public Tarefa getTarefa(@PathVariable Long id) {
    return tarefaService.getTarefa(id);
  }

  @DeleteMapping("/{id}")
  public void deleteTarefa(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
    checkAdmin(jwt);
    tarefaService.deleteTarefa(id);
  }

  @PostMapping("") 
  public Tarefa createTarefa(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateTarefaDTO createTarefaDTO) {
    String email = jwt.getClaimAsString(NAMESPACE + "email");
    return tarefaService.createTarefa(createTarefaDTO, email);
  }

  private void checkAdmin(Jwt jwt) {
    List<String> roles = jwt.getClaimAsStringList(NAMESPACE + "roles");
        if (roles == null || !roles.contains("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Apenas ADMIN pode executar esta ação");
        }
  }
}

