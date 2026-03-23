package br.com.openai.ecommerce.controller;

import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;
import com.theokanning.openai.service.OpenAiService;

import java.time.Duration;
import java.util.Arrays;

import br.com.openai.ecommerce.services.Services;

public class IdentificadorDePerfil {

    public static void main(String[] args) {
        var promptUser = Services.carregarClientesDoArquivo();
        var promptSistema = """
                Identifique o perfil de compra de cada cliente.
                
                A resposta deve ser:
                
                Cliente - descreva o perfil do cliente em três palavras
                """;

        Services.executeRequest(promptUser,promptSistema);
    }


}