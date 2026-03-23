package br.com.openai.ecommerce.services;

import com.knuddels.jtokkit.Encodings;
import com.knuddels.jtokkit.api.ModelType;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;
import com.theokanning.openai.service.OpenAiService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.Arrays;

public class Services {

    public static void executeRequest(String promptUser, String  promptSystem){
        var API_KEY = System.getenv("OPENAI_KEY");
        OpenAiService openAI = new OpenAiService(API_KEY, Duration.ofSeconds(30));

        var modelAgent = "gpt-3.5-turbo";
        var lengthReturnRequest = 2048;
        var returnRequest = "";
        var product = "tapete-de-yoga";

        int qTokens = contaTokens(promptUser);
        if (qTokens > (4096 - lengthReturnRequest)){
            modelAgent = "gpt-3.5-turbo-16k";
        }

        System.out.println("QTD TOkens: " + qTokens);

        System.out.println("Modelho escolhido: "+ modelAgent);

        var completionRequest  = ChatCompletionRequest
                .builder()
                .model("gpt-3.5-turbo")
                .maxTokens(lengthReturnRequest)
                .messages(Arrays.asList(
                        new ChatMessage(ChatMessageRole.USER.value(), promptUser),
                        new ChatMessage(ChatMessageRole.SYSTEM.value(), promptSystem)
                ))
                .build();

        returnRequest = openAI.createChatCompletion(completionRequest).getChoices().get(0).getMessage().getContent();

        salvarAnalise(product, returnRequest);
    }

    private static void salvarAnalise(String product, String returnRequest) {
        try {
            var path = Path.of("src/main/resources/analises/" + product +".txt");
            Files.writeString(path, returnRequest, StandardOpenOption.CREATE_NEW);
        } catch (Exception e) {
            throw new RuntimeException("MSG_3 - Erro ao salvar o arquivo!", e);
        }
    }

    public static int contaTokens(String prompt){
        var registry = Encodings.newDefaultEncodingRegistry();
        var enc = registry.getEncodingForModel(ModelType.GPT_3_5_TURBO);
        return enc.countTokens(prompt);
    }

    public static String carregarClientesDoArquivo() {
        try {
            var path = Path.of(ClassLoader.getSystemResource("lista_de_compras_100_clientes.csv").toURI());
            return Files.readAllLines(path).toString();
        } catch (Exception e) {
            throw new RuntimeException("MSG_1 - Erro ao carregar o arquivo!", e);
        }
    }

    public static String carregarArquivo(String arquivo) {
        try {
            var path = Path.of("src/main/resources/avaliacoes/" + arquivo + ".txt");
            return Files.readAllLines(path).toString();
        } catch (Exception e) {
            throw new RuntimeException("MSG_2 - Erro ao carregar o arquivo!", e);
        }
    }
}
