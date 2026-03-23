package br.com.projeto.Screenmatch.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);

}
