package agents;

import com.google.adk.agents.LlmAgent;
import com.google.adk.models.langchain4j.LangChain4j;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class GeneralChatModel {

    private static String NAME = "General_Chat_Model";

    public LlmAgent getGeneralChatModel() {
        //  instantiate the Ollama model provider
        ChatModel ollamaChatModel = OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1")
                .modelName("tinyllama:latest")
                .build();

        // wire this model to the llm agent
        return LlmAgent.builder()
                .name(NAME)
                .model(new LangChain4j(ollamaChatModel))
                .description("Agent that has general knowledge about movies.")
                .instruction("You are a helpful agent who can answer user questions about movies")
                .build();
    }
}
