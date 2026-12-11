import java.util.Scanner;

public class SistemaEstacionamento {

    private static final int VALOR_HORA = 5;

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE ESTACIONAMENTO ===");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite o horário que você entrou: ");
            int horaEntrada = scanner.nextInt();

            System.out.print("Digite o horário que você saiu: ");
            int horaSaida = scanner.nextInt();

            while (horaEntrada < 0 || horaEntrada > 23 || horaSaida < 0 || horaSaida > 23) {
                System.out.println("Digite novamente. Horário fora do sistema!");

                System.out.print("Digite o horário que você entrou: ");
                horaEntrada = scanner.nextInt();

                System.out.print("Digite o horário que você saiu: ");
                horaSaida = scanner.nextInt();
            }

            int tempo = horaSaida - horaEntrada;
            int pagar = tempo * VALOR_HORA;

            System.out.println("Seu tempo estacionado foi: " + tempo + " hora(s)");
            System.out.println("Valor a pagar: " + pagar);
        }
    }
}