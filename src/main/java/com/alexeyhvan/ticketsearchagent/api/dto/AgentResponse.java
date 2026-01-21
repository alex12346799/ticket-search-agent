package com.alexeyhvan.ticketsearchagent.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AgentResponse {
    private String destination;
    private String departDate;
    private String returnDate;

    private String thoughts;               // “мнение агента”
    private List<TicketOptionDto> options; // варианты билетов
}
