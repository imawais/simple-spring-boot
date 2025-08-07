package com.example.langchain4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.langchain4j.model.openai.OpenAiChatModel;

@RestController
@RequestMapping("/api")
public class LangchainController {
	@Autowired
    private OpenAiChatModel chatModel;

    @GetMapping("/langchain-test")
    public String testLangchain() {
        return chatModel.generate("Hello, Langchain!");
    }
}
