package com.alexeyhvan.ticketsearchagent.agent.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SearchQuery {
    private String destination;   // например: "Таиланд"
    private LocalDate departDate;  // 2026-01-17
    private LocalDate returnDate;  // 2026-01-29
}
