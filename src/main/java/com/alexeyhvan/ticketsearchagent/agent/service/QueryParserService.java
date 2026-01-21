package com.alexeyhvan.ticketsearchagent.agent.service;

import com.alexeyhvan.ticketsearchagent.agent.model.SearchQuery;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class QueryParserService {

    // Ищем числа: "на 17", "на 17 число", "обратно 29", "на 29"
    private static final Pattern DAY_PATTERN = Pattern.compile("(\\d{1,2})");

    public SearchQuery parse(String text) {
        String normalized = text == null ? "" : text.toLowerCase();

        // destination (пока очень просто)
        String destination = normalized.contains("тайланд") ? "Таиланд" : "Неизвестно";

        // вытащим первые 2 числа как "туда" и "обратно"
        Matcher m = DAY_PATTERN.matcher(normalized);
        Integer d1 = null;
        Integer d2 = null;

        if (m.find()) d1 = Integer.parseInt(m.group(1));
        if (m.find()) d2 = Integer.parseInt(m.group(1));

        // Пока берём текущий год/месяц (потом улучшим)
        LocalDate now = LocalDate.now();
        LocalDate depart = (d1 != null) ? safeDate(now.getYear(), now.getMonthValue(), d1) : null;
        LocalDate ret = (d2 != null) ? safeDate(now.getYear(), now.getMonthValue(), d2) : null;

        return new SearchQuery(destination, depart, ret);
    }

    private LocalDate safeDate(int year, int month, int day) {
        try {
            return LocalDate.of(year, month, day);
        } catch (Exception e) {
            return null;
        }
    }
}
