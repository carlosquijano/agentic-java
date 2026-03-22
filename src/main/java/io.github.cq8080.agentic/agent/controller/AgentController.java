package io.github.cq8080.agentic.agent.controller;

import io.github.cq8080.agentic.agent.component.AgentInfoProvider;
import io.github.cq8080.agentic.agent.memory.model.MessageRecord;
import io.github.cq8080.agentic.agent.memory.service.MemoryService;
import io.github.cq8080.agentic.agent.model.ChatRequest;
import io.github.cq8080.agentic.agent.model.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class AgentController {

    /**
     * Template to stitch history and prime the model for an assistant response.
     * The %s acts as the placeholder for the accumulated chat history.
     */
    private static final String CHAT_HISTORY_TEMPLATE = "%s\nassistant: ";

    private final ChatClient chatClient;
    private final AgentInfoProvider agentInfo;
    private final MemoryService memoryService;

    public AgentController(
            ChatClient.Builder builder,
            AgentInfoProvider agentInfo,
            MemoryService memoryService,
            @Value("classpath:prompts/system.st") Resource base,
            @Value("${agent.system-prompt-path:}") Resource external
    ) throws IOException {

        this.memoryService = memoryService;
        this.agentInfo = agentInfo;
        this.chatClient = builder
                .defaultSystem(loadPrompt(base, external))
                .build();
    }

    @PostMapping("/api/chat")
    public Mono<ChatResponse> chat(@RequestBody ChatRequest request) {
        var instanceId = agentInfo.getInstanceId();
        var thread = agentInfo.getThreadInfo();
        var agentName = agentInfo.getAgentName();

        // 1. Resolve conversation thread
        UUID chatId = (request.conversationId() != null) ? request.conversationId() : UUID.randomUUID();

        // 2. Save User message to Memory
        memoryService.saveMessage(new MessageRecord(null, chatId, "user", request.message(), null));

        // 3. Construct history context from the vault
        String history = memoryService.getHistory(chatId).stream()
                .map(m -> m.role() + ": " + m.content())
                .collect(Collectors.joining("\n"));

        // 4. Prime the AI using our documented template
        String primedPrompt = String.format(CHAT_HISTORY_TEMPLATE, history);

        return chatClient.prompt()
                .user(primedPrompt)
                .stream()
                .content()
                .collect(Collectors.joining())
                .map(aiMessage -> {
                    memoryService.saveMessage(new MessageRecord(null, chatId, "assistant", aiMessage, null));
                    return new ChatResponse(instanceId, agentName, thread, aiMessage);
                });
    }

    static String loadPrompt(Resource... resources) throws IOException {
        var sb = new StringBuilder();
        for (var r : resources) {
            if (r != null && r.exists()) {
                sb.append(r.getContentAsString(StandardCharsets.UTF_8)).append("\n\n");
            }
        }
        return sb.toString().strip();
    }
}