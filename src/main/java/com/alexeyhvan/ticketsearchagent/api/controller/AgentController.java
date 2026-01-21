package com.alexeyhvan.ticketsearchagent.api.controller;


import com.alexeyhvan.ticketsearchagent.api.dto.AgentRequest;
import com.alexeyhvan.ticketsearchagent.api.dto.AgentResponse;
import com.alexeyhvan.ticketsearchagent.agent.service.TicketSearchAgent;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agent")
public class AgentController {

    private final TicketSearchAgent agent;

    @PostMapping("/ask")
    public AgentResponse ask(@Valid @RequestBody AgentRequest request) {
        return agent.handle(request);
    }
}
