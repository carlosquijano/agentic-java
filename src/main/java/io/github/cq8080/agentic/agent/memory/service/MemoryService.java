package io.github.cq8080.agentic.agent.memory.service;

import io.github.cq8080.agentic.agent.memory.entity.ConversationMessage;
import io.github.cq8080.agentic.agent.memory.model.MessageRecord;
import io.github.cq8080.agentic.agent.memory.repository.ConversationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Service layer for conversation memory management.
 * Bridges the gap between persistent entities (Metal) and immutable records (Poetry).
 */
@Service
public class MemoryService {

    private final ConversationRepository repository;

    public MemoryService(ConversationRepository repository) {
        this.repository = repository;
    }

    /**
     * Persists a new message into the conversation history.
     */
    @Transactional
    public void saveMessage(MessageRecord record) {
        ConversationMessage entity = new ConversationMessage();
        entity.setConversationId(record.conversationId());
        entity.setRole(record.role());
        entity.setContentFromString(record.content());
        repository.save(entity);
    }

    /**
     * Retrieves the full history of a conversation thread.
     */
    @Transactional(readOnly = true)
    public List<MessageRecord> getHistory(UUID conversationId) {
        return repository.findByConversationIdOrderByCreatedAtAsc(conversationId)
                .stream()
                .map(this::mapToRecord)
                .toList();
    }

    /**
     * Internal mapper from Entity to Record.
     */
    private MessageRecord mapToRecord(ConversationMessage entity) {
        return new MessageRecord(
                entity.getId(),
                entity.getConversationId(),
                entity.getRole(),
                entity.getContentAsString(),
                entity.getCreatedAt()
        );
    }
}
