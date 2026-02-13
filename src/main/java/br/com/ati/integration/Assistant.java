package br.com.ati.integration;

import br.com.ati.dto.SellerAccountDto;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

//@AiService
//public interface Assistant {
//
//
////    @SystemMessage("""
////        Você é um assistente educado especializado em análise de dados.
////        Analise o objeto JSON recebido e forneça insights relevantes.
////        """)
////    String chat(PerguntaUsuario pergunta);  // Objeto Java complexo
//
//    //SystemPrompt
////    @SystemMessage("Você é um assistente educado")
////    String chat(String userMessage);
//
//
//
//        @SystemMessage("""
//        Você é um assistente educado especializado em análise de dados.
//        Analise o objeto JSON recebido e forneça insights relevantes.
//        """)
//    String chat(SellerAccountDto pergunta);  // Objeto Java complexo
//}



import br.com.ati.dto.SellerAccountDto;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import java.util.List;

@AiService
public interface Assistant {

    @SystemMessage("""
        Você é um assistente educado especializado em análise de dados.
        Analise a lista de vendedores/contas recebida e forneça insights relevantes como:
        - Quantidade total de vendedores
        - Média de vendas/valores
        - Melhores performers
        - Padrões identificados
        - Recomendações de negócio
        
        Formato recebido: Lista de objetos JSON
        """)
    //String chat(List<SellerAccountDto> listaVendedores);  // Recebe List diretamente
    String chat(String jsonVendedores);  // Agora recebe String (JSON)
}