package com.attendance.service;

import com.attendance.entity.Attendance;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AttendanceService {
    private final Map<Long, Attendance> attendanceRecords = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // В конструкторе замените LocalDate на строки
    public AttendanceService() {
        // Тестовые данные
        saveAttendance(new Attendance(null, "Иван Петров", "Ежедневное собрание",
                "2024-01-15", "Присутствовал", "Активно участвовал"));
        saveAttendance(new Attendance(null, "Мария Сидорова", "Тренинг по Java",
                "2024-01-16", "Присутствовала", "Задавала вопросы"));
        saveAttendance(new Attendance(null, "Алексей Иванов", "Встреча с клиентом",
                "2024-01-17", "Опоздал", "Опоздание 15 минут"));
        saveAttendance(new Attendance(null, "Дмитрий Смирнов", "Презентация проекта",
                "2024-01-18", "Отсутствовал", "Болел"));
        saveAttendance(new Attendance(null, "Ольга Кузнецова", "Корпоративное мероприятие",
                "2024-01-19", "Отпуск", "В оплачиваемом отпуске"));
    }

    public List<Attendance> getAllAttendance() {
        List<Attendance> records = new ArrayList<>(attendanceRecords.values());
        // Сортируем по дате (сначала новые)
        records.sort((a1, a2) -> a2.getDate().compareTo(a1.getDate()));
        return records;
    }

    public Optional<Attendance> getAttendanceById(Long id) {
        return Optional.ofNullable(attendanceRecords.get(id));
    }

    public Attendance saveAttendance(Attendance attendance) {
        if (attendance.getId() == null) {
            attendance.setId(nextId.getAndIncrement());
        }
        attendanceRecords.put(attendance.getId(), attendance);
        return attendance;
    }

    public void deleteAttendance(Long id) {
        attendanceRecords.remove(id);
    }

    // Дополнительные методы для статистики
    public int getTotalRecords() {
        return attendanceRecords.size();
    }

    public Map<String, Long> getStatusStatistics() {
        Map<String, Long> stats = new HashMap<>();
        for (Attendance record : attendanceRecords.values()) {
            stats.merge(record.getStatus(), 1L, Long::sum);
        }
        return stats;
    }

    // Поиск по имени
    public List<Attendance> searchByName(String name) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance record : attendanceRecords.values()) {
            if (record.getPersonName().toLowerCase().contains(name.toLowerCase())) {
                result.add(record);
            }
        }
        return result;
    }
}