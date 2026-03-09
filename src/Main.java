import java.util.Scanner;

public class Main {
    // Constantes
    private static final int MESES_NO_ANO = 12;
    private static final int DIAS_NO_MES = 31;
    private static final int HORAS_NO_DIA = 24;
    private static final int OPCAO_SAIR = 0;

    // Estado da aplicação
    private static final String[][][] agenda = new String[MESES_NO_ANO][DIAS_NO_MES][HORAS_NO_DIA];
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        executarAgenda();
    }

    private static void executarAgenda() {
        int opcao = -1;

        while (opcao != OPCAO_SAIR) {
            exibirMenu();
            opcao = lerOpcaoMenu();
            processarOpcao(opcao);
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE AGENDA ===");
        System.out.println("1 - Agendar compromisso");
        System.out.println("2 - Verificar compromisso");
        System.out.println("3 - Alterar compromisso");
        System.out.println("4 - Limpar agenda");
        System.out.println("5 - Exibir agenda");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcaoMenu() {
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            return opcao;
        } catch (Exception e) {
            scanner.nextLine(); // Limpar buffer em caso de erro
            return -1;
        }
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                marcarCompromisso();
                break;
            case 2:
                verificarCompromisso();
                break;
            case 3:
                alterarCompromisso();
                break;
            case 4:
                limparAgenda();
                break;
            case 5:
                exibirAgenda();
                break;
            case OPCAO_SAIR:
                System.out.println("\nEncerrando o sistema. Até logo!");
                break;
            default:
                System.out.println("\n Opção inválida! Tente novamente.");
        }
    }

    // Classe interna para representar uma data/hora
    private static class DataHora {
        int mes;
        int dia;
        int hora;

        DataHora(int mes, int dia, int hora) {
            this.mes = mes;
            this.dia = dia;
            this.hora = hora;
        }

        boolean isValida() {
            return mes >= 0 && mes < MESES_NO_ANO
                    && dia >= 0 && dia < DIAS_NO_MES
                    && hora >= 0 && hora < HORAS_NO_DIA;
        }
    }

    private static DataHora lerDataHoraDoUsuario() {
        System.out.println("\n--- Informe a data e hora ---");

        int mes = lerNumero("Mês (1-12): ", 1, 12) - 1;
        int dia = lerNumero("Dia (1-31): ", 1, 31) - 1;
        int hora = lerNumero("Hora (0-23): ", 0, 23);

        return new DataHora(mes, dia, hora);
    }

    private static int lerNumero(String mensagem, int minimo, int maximo) {
        while (true) {
            try {
                System.out.print(mensagem);
                int numero = scanner.nextInt();
                scanner.nextLine(); // Limpar buffer

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println(" Valor deve estar entre " + minimo + " e " + maximo);
            } catch (Exception e) {
                scanner.nextLine(); // Limpar buffer
                System.out.println(" Por favor, digite um número válido!");
            }
        }
    }

    private static void exibirAgenda() {
        System.out.println("\n=== AGENDA COMPLETA ===");
        boolean encontrouCompromissos = false;

        for (int mes = 0; mes < agenda.length; mes++) {
            for (int dia = 0; dia < agenda[mes].length; dia++) {
                for (int hora = 0; hora < agenda[mes][dia].length; hora++) {
                    if (agenda[mes][dia][hora] != null) {
                        System.out.printf(" %02d/%02d às %02d:00h - %s%n",
                                dia + 1, mes + 1, hora, agenda[mes][dia][hora]);
                        encontrouCompromissos = true;
                    }
                }
            }
        }

        if (!encontrouCompromissos) {
            System.out.println(" Nenhum compromisso agendado.");
        }
    }

    private static void limparAgenda() {
        System.out.print("\n  Tem certeza que deseja limpar toda a agenda? (S/N): ");
        String confirmacao = scanner.nextLine().trim().toUpperCase();

        if (!confirmacao.equals("S")) {
            System.out.println(" Operação cancelada.");
            return;
        }

        for (int mes = 0; mes < agenda.length; mes++) {
            for (int dia = 0; dia < agenda[mes].length; dia++) {
                for (int hora = 0; hora < agenda[mes][dia].length; hora++) {
                    agenda[mes][dia][hora] = null;
                }
            }
        }
        System.out.println(" Agenda limpa com sucesso!");
    }

    private static void marcarCompromisso() {
        DataHora dataHora = lerDataHoraDoUsuario();

        if (agenda[dataHora.mes][dataHora.dia][dataHora.hora] != null) {
            System.out.println("\n Já existe um compromisso para esta data/hora:");
            System.out.println("   " + agenda[dataHora.mes][dataHora.dia][dataHora.hora]);
            System.out.print("\nDeseja substituir? (S/N): ");
            String confirmacao = scanner.nextLine().trim().toUpperCase();

            if (!confirmacao.equals("S")) {
                System.out.println(" Operação cancelada.");
                return;
            }
        }

        System.out.print("Digite o compromisso: ");
        String compromisso = scanner.nextLine().trim();

        if (compromisso.isEmpty()) {
            System.out.println(" Compromisso não pode ser vazio!");
            return;
        }

        agenda[dataHora.mes][dataHora.dia][dataHora.hora] = compromisso;
        System.out.println(" Compromisso agendado com sucesso!");
    }

    private static void verificarCompromisso() {
        DataHora dataHora = lerDataHoraDoUsuario();

        String compromisso = agenda[dataHora.mes][dataHora.dia][dataHora.hora];

        if (compromisso != null) {
            System.out.printf("\n Compromisso para %02d/%02d às %02d:00h:%n",
                    dataHora.dia + 1, dataHora.mes + 1, dataHora.hora);
            System.out.println("   " + compromisso);
        } else {
            System.out.println("\n Não há compromisso agendado para esta data/hora.");
        }
    }

    private static void alterarCompromisso() {
        DataHora dataHora = lerDataHoraDoUsuario();

        String compromissoAtual = agenda[dataHora.mes][dataHora.dia][dataHora.hora];

        if (compromissoAtual == null) {
            System.out.println("\n Não há compromisso agendado para esta data/hora.");
            System.out.println("Use a opção 1 para agendar um novo compromisso.");
            return;
        }

        System.out.println("\n Compromisso atual: " + compromissoAtual);
        System.out.print("Digite o novo compromisso: ");
        String novoCompromisso = scanner.nextLine().trim();

        if (novoCompromisso.isEmpty()) {
            System.out.println(" Compromisso não pode ser vazio!");
            return;
        }

        agenda[dataHora.mes][dataHora.dia][dataHora.hora] = novoCompromisso;
        System.out.println(" Compromisso alterado com sucesso!");
    }

}
