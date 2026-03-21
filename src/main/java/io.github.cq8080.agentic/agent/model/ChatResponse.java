package io.github.cq8080.agentic.agent.model;

public record ChatResponse(
    String instanceId,
    String agentName,
    String thread,
    String response
) {}