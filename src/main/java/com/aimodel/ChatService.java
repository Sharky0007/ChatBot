package com.aimodel;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;

import com.aimodel.interfaces.NotesAssistant;
import com.aimodel.interfaces.ToolsAssistant;


public class ChatService {
    public void Chat(){
     ChatModel model = OllamaChatModel.builder()
            .baseUrl("http://localhost:11434")
            .modelName("llama3.2")
            .numCtx(8192)
            .temperature(0.0)
            .build();

        NotesAssistant noteAssistant = AiServices.builder(NotesAssistant.class)
            .chatModel(model)
            .chatMemory(MessageWindowChatMemory.withMaxMessages(30))
            .contentRetriever(EmbeddingStoreContentRetriever.from(new RAGTool().readFromDoc()))
            .build();

        ToolsAssistant toolAssistant = AiServices.builder(ToolsAssistant.class)
            .chatModel(model)
            .tools(new ChatTools())
            .build();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Asta is ready to help you here. Ask a question or Type 'exit' to quit.");

        while (true) {
            System.out.print("You: ");
            String question = scanner.nextLine();
            String answer;

            if (question.equalsIgnoreCase("exit")) break;
            else if (question.contains("how many days")) {
                String date = noteAssistant.chat("What is the date of the exam mentioned here: " + question
                    + "? Reply with ONLY the date in yyyy-MM-dd format.");
                answer = toolAssistant.chat("How many days are there until " + date.trim() + "?");
            } else if (question.contains("today") || question.contains("date") || question.contains("add") || question.contains("days left")) {
                answer = toolAssistant.chat(question);
            } else {
                answer = noteAssistant.chat(question);
            }
            System.out.println("Asta: " + answer);
        }

        scanner.close();
    }
}
