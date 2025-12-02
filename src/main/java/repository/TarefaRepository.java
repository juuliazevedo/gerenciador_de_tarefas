package main.java.repository;

import main.java.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaRepository {

    // listaTarefas é o banco de dados na memória
    private final List<Tarefa> listaTarefas = new ArrayList<>();

    // Gera o contador do ID (autoincrementado)
    private static int contadorId = 1;

    public void cadastrarTarefa(Tarefa tarefa) {
        tarefa.setId(contadorId++); // Mantém o autoincremento
        listaTarefas.add(tarefa);
    }

    public void listarTarefas() {

        if (listaTarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.\n");
            return;
        }
        for (Tarefa tarefaCadastrada : listaTarefas) {
            System.out.println(tarefaCadastrada.toString());

        }
    }

    public Tarefa buscarPorId(int id) {
        for (Tarefa tarefa : listaTarefas) {
            if (tarefa.getId() == id) {
                return tarefa;
            }
        }
        return null;
    }

    public void atualizarTarefa(Tarefa tarefaAtualizada) {

        for (int i = 0; i < listaTarefas.size(); i++) {
            Tarefa tarefa = listaTarefas.get(i);

            if (tarefa.getId().equals(tarefaAtualizada.getId())) {
                // Substitui a tarefa antiga pela nova
                listaTarefas.set(i, tarefaAtualizada);
                return;
            }
        }
    }

    public boolean excluirTarefa(int id) {

        Tarefa tarefaParaExcluir = null;

        for (Tarefa tarefa : listaTarefas) {
            if (tarefa.getId() == id) {
                tarefaParaExcluir = tarefa;
                break;
            }
        }
        if (tarefaParaExcluir != null) {
            listaTarefas.remove(tarefaParaExcluir);
            return true;
        }
        return false;
    }
}
