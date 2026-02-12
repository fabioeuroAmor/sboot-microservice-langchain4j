package br.com.ati.integration;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface Assistant {

    @SystemMessage("Você é um assistente educado")
    String chat(String userMessage);
}