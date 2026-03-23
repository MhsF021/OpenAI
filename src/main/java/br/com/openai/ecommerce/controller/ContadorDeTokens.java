package br.com.openai.ecommerce.controller;

import br.com.openai.ecommerce.services.Services;

public class ContadorDeTokens {
    public static void main (String[] args){

        var prompt = "Faça a contagem de quantos tokens tem nesse frase";
        int qTokens = Services.contaTokens(prompt);
        System.out.println("Quantidade de tokens: " + qTokens);
    }

}
