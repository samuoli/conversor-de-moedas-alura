package servicos;

import java.util.Map;

public class ConversorServico {
    public double realizarConversao(Map<String, Double> taxas,String moedaDestino, double valorAConverter){
        //Busca taxa dentro do map recebido.
        Double taxa = taxas.get(moedaDestino);

        //Verifica se é nulo
        if (taxa == null){
            throw new RuntimeException("Moeda não encontrada no sistema!");
        }

        return valorAConverter * taxa;
    }
}
