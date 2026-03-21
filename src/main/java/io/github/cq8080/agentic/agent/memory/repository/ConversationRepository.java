package io.github.cq8080.agentic.agent.memory.repository;

import io.github.cq8080.agentic.agent.memory.entity.ConversationMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

/**
 * Repository interface for ConversationMessage persistence.
 */
@Repository
public interface ConversationRepository extends JpaRepository<ConversationMessage, UUID> {

    /**
     * Finds messages by conversation ID, ordered by creation time.
     */
    List<ConversationMessage> findByConversationIdOrderByCreatedAtAsc(UUID conversationId);

    /**
     * Purges history for a specific thread.
     */
    void deleteByConversationId(UUID conversationId);
}
