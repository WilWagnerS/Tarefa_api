package br.com.senac.Tarefa_api.repositorios;

import br.com.senac.Tarefa_api.entidades.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TarefaRepositorio extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByDataInicio(LocalDate DataInicio);
    List<Tarefa> findByNomeContaining(String Nome);
}