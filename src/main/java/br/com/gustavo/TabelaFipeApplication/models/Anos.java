package br.com.gustavo.TabelaFipeApplication.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Anos(String codigo) {
}
