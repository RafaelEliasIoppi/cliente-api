package com.rafael.clienteapi;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EstatisticasResponseDTO {

    @JsonProperty("sum")
    private Double soma;

    @JsonProperty("avg")
    private Double media;

    @JsonProperty("max")
    private Double maximo;

    @JsonProperty("min")
    private Double minimo;

    @JsonProperty("count")
    private Integer quantidade;

    public Double getSoma() { return soma; }
    public void setSoma(Double soma) { this.soma = soma; }

    public Double getMedia() { return media; }
    public void setMedia(Double media) { this.media = media; }

    public Double getMaximo() { return maximo; }
    public void setMaximo(Double maximo) { this.maximo = maximo; }

    public Double getMinimo() { return minimo; }
    public void setMinimo(Double minimo) { this.minimo = minimo; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}
