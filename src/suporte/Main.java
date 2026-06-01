package suporte;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));

        SistemaDeChamado sistema = new SistemaDeChamado();
        Scanner scanner = new Scanner(new InputStreamReader(new FileInputStream(FileDescriptor.in), StandardCharsets.UTF_8));

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== Suporte de TI - Escola Estadual ===");
            System.out.println("[1] Registrar chamado");
            System.out.println("[2] Atender proximo chamado");
            System.out.println("[3] Consultar proximo chamado");
            System.out.println("[4] Quantidade de chamados");
            System.out.println("[5] Listar fila completa");
            System.out.println("[0] Encerrar");
            System.out.print("Opcao: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Entrada invalida.");
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    int prioridade = lerPrioridade(scanner);
                    System.out.print("Descricao: ");
                    String descricao = scanner.nextLine();
                    System.out.print("Solicitante: ");
                    String solicitante = scanner.nextLine();
                    sistema.adicionar(new Chamado(prioridade, descricao, solicitante));
                    System.out.println("Chamado registrado com sucesso!");
                    break;
                case 2:
                    try {
                        System.out.println("Atendendo: " + sistema.proximo());
                    } catch (FilaVaziaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("Proximo: " + sistema.consultarOProximo());
                    } catch (FilaVaziaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Chamados aguardando: " + sistema.tamanho());
                    break;
                case 5:
                    if (sistema.isEmpty()) {
                        System.out.println("Nenhum chamado na fila.");
                    } else {
                        System.out.print(sistema);
                    }
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }

        scanner.close();
    }

    private static int lerPrioridade(Scanner scanner) {
        while (true) {
            System.out.print("Prioridade (1 = critico, 2 = alto, 3 = normal): ");
            if (scanner.hasNextInt()) {
                int p = scanner.nextInt();
                scanner.nextLine();
                if (p >= 1) return p;
            } else {
                scanner.nextLine();
            }
            System.out.println("Valor invalido. Tente novamente.");
        }
    }
}
