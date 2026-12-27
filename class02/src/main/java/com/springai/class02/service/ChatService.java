package com.springai.class02.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Slf4j
public class ChatService {

    private final ChatClient groqChatClient;

    private final ChatClient openAiChatClient;

    @Value("classpath:/prompts/system-prompt.st")
    private Resource resource;

    public ChatService(@Qualifier("groqChatClient") ChatClient chatClient,
                       @Qualifier("openAiChatModel") ChatModel chatModel) {
        this.groqChatClient = chatClient;
        this.openAiChatClient = ChatClient.builder(chatModel).build();
    }

    public ChatResponse chat(String query) {
        //UserMessage userMessage = new UserMessage(query);
        //SystemMessage systemMessage = new SystemMessage("You are a senior java developer");
        /*SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
                .resource(resource)
                .build();*/
        Prompt systemPrompt = new Prompt(new SystemMessage(resource));
        //Prompt systemPrompt = systemPromptTemplate.create(Map.of("user", "Dhruv"));
        try {
            return openAiChatClient
                    .prompt()
                    .user(query)
                    .call()
                    .chatResponse();
        } catch (Exception e) {
            log.error("Exception occurred: {}", e);
            throw e;
        }
    }

    public Flux<String> stream(String query) {
        //UserMessage userMessage = new UserMessage(query);
        //SystemMessage systemMessage = new SystemMessage("You are a senior java developer");
        /*SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
                .resource(resource)
                .build();*/
        //Prompt systemPrompt = new Prompt(new SystemMessage(resource));
        //Prompt systemPrompt = systemPromptTemplate.create(Map.of("user", "Dhruv"));
        return openAiChatClient
                .prompt()
                .user(query)
                .stream()
                .content();
    }

}
