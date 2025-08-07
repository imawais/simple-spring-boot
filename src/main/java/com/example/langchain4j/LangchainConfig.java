package com.example.langchain4j;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;

@Configuration
public class LangchainConfig {
    @Bean
    OpenAiChatModel openAIModel() {
	        // Set up the OpenAI model (or any other language model you want to use)
		 return OpenAiChatModel.withApiKey("");
	    }

    @Bean
    OpenAiEmbeddingModel openAIEmbedding() {
	        // Set up the OpenAI embeddings (or any other embedding model)
	    	return OpenAiEmbeddingModel.withApiKey("");
	    }
}
