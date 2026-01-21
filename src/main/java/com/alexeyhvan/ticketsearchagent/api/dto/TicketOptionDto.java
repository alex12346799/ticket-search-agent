package com.alexeyhvan.ticketsearchagent.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TicketOptionDto {
    private String source;   // например: "aviasales"
    private String title;    // коротко: "Bishkek -> Bangkok"
    private String price;    // пока строкой: "от 35 000 KGS"
    private String url;      // ссылка
}
