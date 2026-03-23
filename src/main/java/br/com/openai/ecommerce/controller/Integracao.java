package br.com.openai.ecommerce.controller;

import br.com.openai.ecommerce.services.Services;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;
import com.theokanning.openai.service.OpenAiService;

import java.util.Arrays;

public class Integracao {

    public static void main(String[] args) {
        var promptUser = "Crie 5 produtos para um ecommerce";
        var promptSystem =  """
                            Você é um gerador fictício de produtos para um site de e-commerce
                            e precisa gerar apenas os nomes dos produtos para o usuário.
                            """;

        Services.executeRequest(promptUser, promptSystem);

    }
}
