package com.springai.class02.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean("groqChatModel")
    public ChatModel groqChatModel(@Value("${GROQ_API_KEY}") String apikey) {
        OpenAiChatOptions openAiChatOptions = OpenAiChatOptions.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .model("openai/gpt-oss-120b")
                .apiKey(apikey)
                .temperature(0.9)
                .build();
        return OpenAiChatModel.builder()
                .options(openAiChatOptions)
                .build();
    }

    @Bean("groqChatClient")
    public ChatClient groqChatClient(@Qualifier("groqChatModel") ChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}
