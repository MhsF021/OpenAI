package br.com.openai.ecommerce.controller;

import br.com.openai.ecommerce.services.Services;

public class Avaliacao {
    public static void main(String[] args) {
        var promptSystem = """
                Você é um analisador de avaliações de produtos.
                Escreva um parágrafo com até 50 palavras resumindo as avaliações e depois atribua qual o sentimento geral para o produto.
                Identifique também 3 pontos fortes e 3 pontos fracos identificados a partir das avaliações.
                
                #### Formato de saída
                Nome do produto:
                Resumo das avaliações: [resuma em até 50 palavras]
                Sentimento geral: [deve ser: POSITIVO, NEUTRO ou NEGATIVO]
                Pontos fortes: [3 bullets points]
                Pontos fracos: [3 bullets points]
                """;

        var produto = "tapete-de-yoga";

        var promptUser = Services.carregarArquivo(produto);

        Services.executeRequest(promptUser, promptSystem);

    }
}
