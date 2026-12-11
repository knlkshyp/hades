package ai.hades;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class HadesConfiguration {

    private static final String SYSTEM_PROMPT_PATH = "classpath:/prompts/hades-system-prompt.st";
    private static final double TEMPERATURE = 0.4;
    private static final int MAX_MESSAGES = 20;
    private static final double FREQUENCY_PENALTY = 0.4;
    private static final int MAX_TOKENS = 800;

    @Value(SYSTEM_PROMPT_PATH)
    private Resource systemPrompt;

    @Bean
    public MessageWindowChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(MAX_MESSAGES)
                .build();
    }

    @Bean
    public MessageChatMemoryAdvisor messageChatMemoryAdvisor(MessageWindowChatMemory chatMemory) {
        return MessageChatMemoryAdvisor.builder(chatMemory)
                .build();
    }

    @Bean
    public OpenAiChatOptions.Builder openAiChatOptions() {
        return OpenAiChatOptions.builder()
                .temperature(TEMPERATURE)
                .maxTokens(MAX_TOKENS)
                .frequencyPenalty(FREQUENCY_PENALTY);
    }

    @Bean
    public ChatClient chatClient(OpenAiChatModel model, MessageChatMemoryAdvisor chatMemoryAdvisor, OpenAiChatOptions.Builder chatOptionsBuilder) {

        return ChatClient.builder(model)
                .defaultAdvisors(new SimpleLoggerAdvisor(), chatMemoryAdvisor)
                .defaultSystem(systemPrompt)
                .defaultOptions(chatOptionsBuilder)
                .build();
    }
}