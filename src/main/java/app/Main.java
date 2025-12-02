package main.java.app;
import java.util.Scanner;
import main.java.repository.TarefaRepository;
import main.java.service.TarefaService;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        TarefaRepository tarefaRepository = new TarefaRepository();
        TarefaService tarefaService = new TarefaService(tarefaRepository);

        int escolhaDoUsuario;

        do {
            System.out.println("--------- MENU ---------");
            System.out.println("1 - Cadastrar a tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Atualizar tarefa");
            System.out.println("4 - Excluir tarefa");
            System.out.println("5 - Sair/Encerrar");
            System.out.print("\nDigite o número da sua escolha: ");

            escolhaDoUsuario = entrada.nextInt();

            switch (escolhaDoUsuario) {
                case 1:
                    tarefaService.cadastrarTarefa();
                    break;
                case 2:
                    tarefaService.listarTarefas();
                    break;
                case 3:
                    tarefaService.atualizarTarefa();
                    break;
                case 4:
                    tarefaService.excluirTarefa();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida! Digite novamente.\n");
            }
        } while (escolhaDoUsuario != 5);
        entrada.close();

    }
}