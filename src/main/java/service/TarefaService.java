package main.java.service;

import main.java.model.Tarefa;
import main.java.repository.TarefaRepository;

import java.time.LocalDate;
import java.util.Scanner;

public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final Scanner input = new Scanner(System.in);

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void cadastrarTarefa() {

        System.out.println("\nCadastrando tarefa...");

        System.out.print("Título: ");
        String titulo = input.nextLine();

        System.out.print("Descrição: ");
        String descricao = input.nextLine();

        System.out.print("Data de conclusão (AAAA-MM-DD): ");
        String dataTexto = input.nextLine();
        LocalDate dataConclusao = LocalDate.parse(dataTexto);

        Tarefa novaTarefa = new Tarefa(null, titulo, descricao, dataConclusao);
        tarefaRepository.cadastrarTarefa(novaTarefa);

        System.out.println("Tarefa cadastrada com sucesso!!\n");
    }

    public void listarTarefas() {

        System.out.println("\nListando tarefas...");
        tarefaRepository.listarTarefas();
        System.out.println("\n");
    }

    public void atualizarTarefa() {

        System.out.println("\nAtualizando tarefa...");

        tarefaRepository.listarTarefas();

        System.out.print("\nDigite o ID da tarefa que deseja atualizar: ");
        int idTarefa = Integer.parseInt(input.nextLine());

        Tarefa tarefa = tarefaRepository.buscarPorId(idTarefa);

        if (tarefa == null) {
            System.out.println("ID não encontrado!\n");
            return;
        }

        System.out.println("\nPreencha o que deseja alterar ou digite novamente no campo escolhido");

        System.out.print("Título: ");
        tarefa.setTitulo(input.nextLine());

        System.out.print("Descrição: ");
        tarefa.setDescricao(input.nextLine());

        System.out.print("Data de conclusão (AAAA-MM-DD): ");
        tarefa.setDataConclusao(LocalDate.parse(input.nextLine()));

        tarefaRepository.atualizarTarefa(tarefa);

        System.out.println("Tarefa atualizada com sucesso!\n");
    }

    public void excluirTarefa() {

        System.out.println("\nExcluindo tarefa...");
        tarefaRepository.listarTarefas();

        System.out.print("\nDigite o ID da tarefa que deseja excluir: ");
        int idTarefa = Integer.parseInt(input.nextLine());

        boolean excluiu = tarefaRepository.excluirTarefa(idTarefa);

        if (excluiu) {
            System.out.println("Tarefa excluída com sucesso!\n");
        } else {
            System.out.println("ID inexistente!\n");
        }
    }
}
