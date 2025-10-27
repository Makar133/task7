package com.attendance.entity;

public class Attendance {
    private Long id;
    private String personName;
    private String event;
    private String date;  // Используем String вместо LocalDate
    private String status;
    private String notes;

    public Attendance() {}

    public Attendance(Long id, String personName, String event, String date, String status, String notes) {
        this.id = id;
        this.personName = personName;
        this.event = event;
        this.date = date;
        this.status = status;
        this.notes = notes;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPersonName() { return personName; }
    public void setPersonName(String personName) { this.personName = personName; }

    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    // Метод для получения цветового кода статуса
    public String getStatusColor() {
        switch (status) {
            case "Присутствовал": return "#28a745"; // зеленый
            case "Отсутствовал": return "#dc3545";  // красный
            case "Опоздал": return "#ffc107";       // желтый
            case "Отпуск": return "#17a2b8";        // синий
            default: return "#6c757d";              // серый
        }
    }

    // Метод для получения иконки статуса
    public String getStatusIcon() {
        switch (status) {
            case "Присутствовал": return "✅";
            case "Отсутствовал": return "❌";
            case "Опоздал": return "⚠️";
            case "Отпуск": return "🏖️";
            default: return "❓";
        }
    }
}