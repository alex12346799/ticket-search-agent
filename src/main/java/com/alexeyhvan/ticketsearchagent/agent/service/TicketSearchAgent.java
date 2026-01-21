package com.alexeyhvan.ticketsearchagent.agent.service;

import com.alexeyhvan.ticketsearchagent.agent.model.SearchQuery;
import com.alexeyhvan.ticketsearchagent.api.dto.AgentRequest;
import com.alexeyhvan.ticketsearchagent.api.dto.AgentResponse;
import com.alexeyhvan.ticketsearchagent.api.dto.TicketOptionDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketSearchAgent {

    private final QueryParserService parser;

    public AgentResponse handle(AgentRequest req) {
        SearchQuery q = parser.parse(req.getQuery());

        var options = java.util.List.of(
                new TicketOptionDto("demo", "Bishkek -> Bangkok", "от 35 000 KGS", "https://example.com/1"),
                new TicketOptionDto("demo", "Bishkek -> Phuket", "от 42 000 KGS", "https://example.com/2")
        );

        String thoughts = "Я понял запрос. Пока это демо-варианты. Следующий шаг — подключить реальные источники.";

        return new AgentResponse(
                q.getDestination(),
                String.valueOf(q.getDepartDate()),
                String.valueOf(q.getReturnDate()),
                thoughts,
                options
        );
    }

}
