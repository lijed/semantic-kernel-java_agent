package com.me.jed.sk;

import com.azure.ai.openai.OpenAIAsyncClient;
import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.core.credential.KeyCredential;
import com.microsoft.semantickernel.Kernel;
import com.microsoft.semantickernel.aiservices.openai.chatcompletion.OpenAIChatCompletion;
import com.microsoft.semantickernel.orchestration.InvocationContext;
import com.microsoft.semantickernel.orchestration.ToolCallBehavior;
import com.microsoft.semantickernel.plugin.KernelPluginFactory;
import com.microsoft.semantickernel.services.chatcompletion.ChatCompletionService;
import com.microsoft.semantickernel.services.chatcompletion.ChatHistory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("Please set the OPENAI_API_KEY environment variable.");
            return;
        }
        String model = System.getenv().getOrDefault("OPENAI_MODEL", "gpt-4o-mini");





        //Client
        OpenAIAsyncClient client = new OpenAIClientBuilder()
                .credential(new KeyCredential(apiKey))
                .buildAsyncClient();

        //
        ChatCompletionService chat = OpenAIChatCompletion.builder()
                .withModelId(model)
                .withOpenAIAsyncClient(client)
                .build();

        Kernel kernel = Kernel.builder()
                .withAIService(ChatCompletionService.class, chat)
                .withPlugin(KernelPluginFactory.createFromObject(new TimePlugin(), "Time"))
                .build();

        InvocationContext context = InvocationContext.builder()
                .withToolCallBehavior(ToolCallBehavior.allowAllKernelFunctions(true))
                .build();

        ChatHistory history = new ChatHistory("You are a helpful assistant.");
        Scanner in = new Scanner(System.in);
        System.out.println("Chat started. Type 'exit' to quit.");
        while (true) {
            System.out.print("You > ");
            if (!in.hasNextLine()) break;
            String line = in.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            if (line.isEmpty()) continue;

            history.addUserMessage(line);
            var replies = chat.getChatMessageContentsAsync(history, kernel, context).block();
            if (replies != null && !replies.isEmpty()) {
                var last = replies.get(replies.size() - 1);
                System.out.println("AI  > " + last.getContent());
                history.addAssistantMessage(last.getContent());
            }
        }
    }
}
