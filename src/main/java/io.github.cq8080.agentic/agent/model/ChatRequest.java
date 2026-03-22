package io.github.cq8080.agentic.agent.model;

import java.util.UUID;

/**
 * Request DTO for chat interactions.
 * Includes an optional conversationId to maintain context.
 */
public record ChatRequest(
        String message,
        UUID conversationId
) {}
