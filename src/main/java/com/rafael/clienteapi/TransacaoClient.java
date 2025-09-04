package com.rafael.clienteapi;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

public class TransacaoClient {

    private static final String BASE_DOMAIN = "https://friendly-space-cod-pjrwr664qwqvf6659-3335.app.github.dev";
    private static final String TRANSACAO_URL = BASE_DOMAIN + "/transacao";
    private static final String ESTATISTICA_URL = BASE_DOMAIN + "/estatistica";

    private final RestTemplate restTemplate = new RestTemplate();

    public void healthCheck() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(TRANSACAO_URL + "/health", String.class);
            System.out.println("🔍 Health Check: " + response.getBody());
        } catch (HttpClientErrorException e) {
            System.out.println("❌ Health check falhou: " + e.getStatusCode());
        }
    }

    public void adicionarTransacao() {
        TransacaoRequestDTO dto = new TransacaoRequestDTO(150.0, OffsetDateTime.now(ZoneOffset.of("-03:00")));
        adicionarTransacao(dto);
    }

    public void adicionarTransacao(TransacaoRequestDTO dto) {
        System.out.println("📤 Enviando transação: valor=" + dto.getValor() + ", dataHora=" + dto.getDataHora());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<TransacaoRequestDTO> request = new HttpEntity<>(dto, headers);

        try {
            ResponseEntity<Void> response = restTemplate.postForEntity(TRANSACAO_URL, request, Void.class);
            System.out.println("✅ Transação enviada. Status: " + response.getStatusCode());
        } catch (HttpClientErrorException e) {
            System.out.println("❌ Erro ao enviar transação: " + e.getStatusCode());
        }
    }

    public void limparTransacoes() {
        try {
            restTemplate.delete(TRANSACAO_URL);
            System.out.println("🗑️ Transações deletadas.");
        } catch (HttpClientErrorException e) {
            System.out.println("❌ Erro ao deletar transações: " + e.getStatusCode());
        }
    }

    public EstatisticasResponseDTO consultarEstatisticas(int intervaloBusca) {
        String url = ESTATISTICA_URL + "?intervaloBusca=" + intervaloBusca;

        try {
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
                System.out.println("⚠️ Nenhuma estatística retornada.");
            }

            return estatisticas;

        } catch (HttpClientErrorException.NotFound e) {
            System.out.println("❌ Endpoint não encontrado: " + url);
        } catch (HttpClientErrorException e) {
            System.out.println("❌ Erro ao consultar estatísticas: " + e.getStatusCode());
        }

        return null;
    }
}
