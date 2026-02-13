package br.com.gustavo.TabelaFipeApplication.services;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;

public interface IconvertDados {
    <T> T obterDados(String json, Class<T> classe);
    <T> List<T> obterLista(String json, Class<T> classe) throws JsonProcessingException;
}
