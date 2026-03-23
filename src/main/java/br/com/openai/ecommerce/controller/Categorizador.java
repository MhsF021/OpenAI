package br.com.openai.ecommerce.controller;

import br.com.openai.ecommerce.services.Services;


public class Categorizador {


    public static void main(String[] args) {
        var promptUser = "Produto: escova de dentes";
        var promptSystem =  """
                            Você é um categorizador de produtos.
                            Para cada produto, categorize-os de acordo com o respectivo
                            setor, usando a seguinte estrutura:
                            'Setor principal > Subsetor > Categoria do Produto'.
                            
                            ##### exemplo de uso:
                            Produto: bola de futebol
                            Categorização: esportes > futebol > bola de futebol
                            
                            """;

        Services.executeRequest(promptUser, promptSystem);
    }
}
