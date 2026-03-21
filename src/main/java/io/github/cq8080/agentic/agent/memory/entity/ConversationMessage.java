package io.github.cq8080.agentic.agent.memory.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;
import java.nio.charset.StandardCharsets;

/**
 * Entity representing a chat message.
 * Uses byte[] for content to ensure binary compatibility across DB dialects.
 */
@Entity
@Table(name = "conversation_messages")
public class ConversationMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID conversationId;

    @Column(nullable = false, length = 20)
    private String role;

    /** Binary storage to prevent encoding issues across H2/MySQL/Oracle */
    @Lob
    @Column(nullable = false)
    private byte[] content;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ConversationMessage() {}

    // --- Helper for the Captain ---

    public String getContentAsString() {
        return content != null ? new String(content, StandardCharsets.UTF_8) : null;
    }

    public void setContentFromString(String text) {
        this.content = text != null ? text.getBytes(StandardCharsets.UTF_8) : null;
    }

    // --- Standard Getters/Setters ---
    public UUID getId() { return id; }
    public UUID getConversationId() { return conversationId; }
    public void setConversationId(UUID conversationId) { this.conversationId = conversationId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public byte[] getContent() { return content; }
    public void setContent(byte[] content) { this.content = content; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}