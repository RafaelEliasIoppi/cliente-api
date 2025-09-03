package com.rafael.clienteapi;

import java.time.OffsetDateTime;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class TransacaoClient {

    private static final String BASE_URL = "https://friendly-space-cod-pjrwr664qwqvf6659-3335.app.github.dev/transacao";
    private final RestTemplate restTemplate = new RestTemplate();

    public void healthCheck() {
        ResponseEntity<String> response = restTemplate.getForEntity(BASE_URL + "/health", String.class);
        System.out.println("Health: " + response.getBody());
    }

    public void adicionarTransacao() {
        TransacaoRequestDTO dto = new TransacaoRequestDTO(150.0, OffsetDateTime.now());


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<TransacaoRequestDTO> request = new HttpEntity<>(dto, headers);

        ResponseEntity<Void> response = restTemplate.postForEntity(BASE_URL, request, Void.class);
        System.out.println("POST Status: " + response.getStatusCode());
    }

    public void limparTransacoes() {
        restTemplate.delete(BASE_URL);
        System.out.println("Transações deletadas.");
    }

    public void consultarEstatisticas(int intervaloBusca) {
    String url = "https://friendly-space-cod-pjrwr664qwqvf6659-3335.app.github.dev/estatistica?intervaloBusca=" + intervaloBusca;
    ResponseEntity<EstatisticasResponseDTO> response = restTemplate.getForEntity(url, EstatisticasResponseDTO.class);

    EstatisticasResponseDTO estatisticas = response.getBody();
    if (estatisticas != null) {
        System.out.println("📊 Estatísticas:");
        System.out.println("Soma: " + estatisticas.getSoma());
        System.out.println("Média: " + estatisticas.getMedia());
        System.out.println("Máximo: " + estatisticas.getMaximo());
        System.out.println("Mínimo: " + estatisticas.getMinimo());
        System.out.println("Quantidade: " + estatisticas.getQuantidade());
    } else {
        System.out.println("Nenhuma estatística retornada.");
    }
}


    public static void main(String[] args) throws InterruptedException {
    TransacaoClient client = new TransacaoClient();
    client.healthCheck();
    client.adicionarTransacao();
    // Aguarda meio segundo para garantir que o backend processe a transação
   
        Thread.sleep(500);
        client.consultarEstatisticas(60);
        client.limparTransacoes();

}
}