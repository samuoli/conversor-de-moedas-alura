package main;

import servicos.ConversorServico;
import servicos.ConsultaMoeda;
import  models.Moedas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(java.util.Locale.US);
        ConsultaMoeda consultor = new ConsultaMoeda();
        ConversorServico conversorServico = new ConversorServico();
        int opcao = 0;

        while (opcao != 5) {
            System.out.print("""
                    ********************************************
                    Muito bem-vinde ao Conversor de moedas!
                    1) Dólar(USD) => Real(BRL)
                    2) Real(BRL) => Dólar(USD)
                    3) Euro(EUR) => Real(BRL)
                    4) Yuan Chinês(CNY) => Real(BRL)
                    5) Sair
                    ********************************************
                    """);
            System.out.println("Escolha uma opção: ");
            opcao = scanner.nextInt();

            if (opcao == 5) break;

            try {
                String moedaBase = "";
                String moedaDestino = "";

                switch (opcao) {
                    case 1 -> {
                        moedaBase = "USD";
                        moedaDestino = "BRL";
                    }
                    case 2 -> {
                        moedaBase = "BRL";
                        moedaDestino = "USD";
                    }
                    case 3 -> {
                        moedaBase = "EUR";
                        moedaDestino = "BRL";
                    }
                    case 4 -> {
                        moedaBase = "CNY";
                        moedaDestino = "BRL";
                    }
                    default -> throw new RuntimeException("Opção inválida!");
                }

                System.out.println("Digite o valor a ser convertido: ");
                double valorAConverter = scanner.nextDouble();

                Moedas taxasApi = consultor.buscaMoeda(moedaBase);

                double resultado = conversorServico.realizarConversao(
                        taxasApi.conversion_rates(),
                        moedaDestino,
                        valorAConverter
                );
                System.out.printf("O valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                        valorAConverter, moedaBase, resultado, moedaDestino);
                System.out.println("\nConversão concluída! Deseja fazer outra?\n");
            } catch (Exception e) {
                System.out.println("ERRO: " + e.getMessage());
            }
        }
        System.out.println("Obrigado por usar o conversor!");
    }
}
