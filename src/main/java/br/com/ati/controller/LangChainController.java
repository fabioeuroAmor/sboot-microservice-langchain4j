package br.com.ati.controller;

import br.com.ati.dto.SellerAccountDto;
import br.com.ati.integration.Assistant;
import br.com.ati.service.SellerAccountService;
import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;


@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class LangChainController {

    @Autowired
    ChatLanguageModel chatLanguageModel;

    @Autowired
    Assistant assistant;

    private final SellerAccountService sellerAccountService;

    // Crie o ObjectMapper manualmente em vez de injetar
    private final ObjectMapper objectMapper = new ObjectMapper();


    @PostMapping("/chat-bot")
    public String chatBot(@RequestBody String message) {
        return chatLanguageModel.generate(message);
    }


    @PostMapping("/assistant")
    public String assistant(@RequestBody String message,
                            @RequestParam(value = "name", required = true) String name) {

        try {
            // Busca a lista de vendedores
            List<SellerAccountDto> vendedores = sellerAccountService.findByName(name, message);

            // Converte a lista para JSON formatado
            String jsonVendedores = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(vendedores);

            log.info("Enviando {} vendedores para o assistente", vendedores.size());
            log.debug("JSON enviado: {}", jsonVendedores);

            // Envia o JSON como string para o assistente
            return assistant.chat(jsonVendedores);

        } catch (Exception e) {
            log.error("Erro ao processar requisição", e);
            return "Erro ao processar os dados: " + e.getMessage();
        }
    }


    @PostMapping("/assistant/all")
    public String assistantAll(@RequestBody String message) {

        try {
            // Busca a lista de vendedores
            List<SellerAccountDto> vendedores = sellerAccountService.findAll(message);

            // Converte a lista para JSON formatado
            String jsonVendedores = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(vendedores);

            log.info("Enviando {} vendedores para o assistente", vendedores.size());
            log.debug("JSON enviado: {}", jsonVendedores);

            // Envia o JSON como string para o assistente
            return assistant.chat(jsonVendedores);

        } catch (Exception e) {
            log.error("Erro ao processar requisição", e);
            return "Erro ao processar os dados: " + e.getMessage();
        }
    }

}