package com.rafael.clienteapi;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class TransacaoTestRunner {

    public static void main(String[] args) throws InterruptedException {
        TransacaoClient client = new TransacaoClient();

        // Envia uma transação com data atual
        TransacaoRequestDTO dto = new TransacaoRequestDTO(150.0, OffsetDateTime.now(ZoneOffset.of("-03:00")));
        client.adicionarTransacao(dto);

        // Aguarda 1 segundo para garantir que o backend processe
        Thread.sleep(1000);

        // Consulta estatísticas dos últimos 60 segundos
        client.consultarEstatisticas(60);
    }
}