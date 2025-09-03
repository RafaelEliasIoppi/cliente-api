package com.rafael.clienteapi;

import java.time.OffsetDateTime;

public class TransacaoRequestDTO {
    private Double valor;
    private OffsetDateTime dataHora;

    public TransacaoRequestDTO(Double valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public OffsetDateTime getDataHora() { return dataHora; }
    public void setDataHora(OffsetDateTime dataHora) { this.dataHora = dataHora; }
}
