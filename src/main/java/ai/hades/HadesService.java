package ai.hades;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Service
class HadesService {

    private final static UUID CONVERSATION_ID = UUID.randomUUID();
    public static final String APPEAL = "appeal";

    private final ChatClient chatClient;

    @Value("classpath:/prompts/human-prompt.st")
    private Resource userPrompt;

    HadesService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    Flux<String> stream(String text) {

        return chatClient.prompt()
                .user(promptUserSpec -> promptUserSpec.text(userPrompt)
                        .param(APPEAL, text))
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, CONVERSATION_ID))
                .stream()
                .content();
    }
}