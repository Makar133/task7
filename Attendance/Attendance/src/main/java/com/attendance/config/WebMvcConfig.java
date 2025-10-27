package com.attendance.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.Formatter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(org.springframework.format.FormatterRegistry registry) {
        registry.addFormatter(new LocalDateFormatter());
    }

    public static class LocalDateFormatter implements Formatter<LocalDate> {

        private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        @Override
        public LocalDate parse(String text, Locale locale) {
            System.out.println("=== Парсинг даты: " + text + " ===");
            try {
                return LocalDate.parse(text, formatter);
            } catch (Exception e) {
                System.out.println("Ошибка парсинга даты: " + e.getMessage());
                throw e;
            }
        }

        @Override
        public String print(LocalDate object, Locale locale) {
            return object != null ? object.format(formatter) : "";
        }
    }
}