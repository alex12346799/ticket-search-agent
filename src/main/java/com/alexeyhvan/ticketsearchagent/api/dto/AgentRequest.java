package com.alexeyhvan.ticketsearchagent.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AgentRequest {

    @NotBlank
    private String query; // например: "найти билеты в тайланд на 17... обратно 29..."
}
