package io.github.cq8080.agentic.agent.memory.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Immutable data carrier for chat messages.
 * Pure Java 21 Record for clean, thread-safe data flow.
 */
public record MessageRecord(
        UUID id,
        UUID conversationId,
        String role,
        String content,
        LocalDateTime createdAt
) {}