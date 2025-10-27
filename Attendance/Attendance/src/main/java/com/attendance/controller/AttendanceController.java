package com.attendance.controller;

import com.attendance.entity.Attendance;
import com.attendance.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
    }

    @GetMapping
    public String listAttendance(Model model) {
        model.addAttribute("attendanceList", attendanceService.getAllAttendance());
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("totalRecords", attendanceService.getTotalRecords());
        model.addAttribute("statusStats", attendanceService.getStatusStatistics());
        return "attendance";
    }

    @PostMapping("/add")
    public String addAttendance(@ModelAttribute Attendance attendance, Model model) {
        System.out.println("=== ДОБАВЛЕНИЕ ЗАПИСИ ===");
        System.out.println("Имя: " + attendance.getPersonName());
        System.out.println("Мероприятие: " + attendance.getEvent());
        System.out.println("Дата: " + attendance.getDate());
        System.out.println("Статус: " + attendance.getStatus());
        System.out.println("Примечания: " + attendance.getNotes());

        try {
            attendanceService.saveAttendance(attendance);
            return "redirect:/attendance";
        } catch (Exception e) {
            System.out.println("ОШИБКА: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Ошибка при сохранении: " + e.getMessage());
            model.addAttribute("attendanceList", attendanceService.getAllAttendance());
            model.addAttribute("totalRecords", attendanceService.getTotalRecords());
            model.addAttribute("statusStats", attendanceService.getStatusStatistics());
            return "attendance";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Attendance> attendance = attendanceService.getAttendanceById(id);
        if (attendance.isPresent()) {
            model.addAttribute("attendance", attendance.get());
            model.addAttribute("attendanceList", attendanceService.getAllAttendance());
            model.addAttribute("totalRecords", attendanceService.getTotalRecords());
            model.addAttribute("statusStats", attendanceService.getStatusStatistics());
            return "attendance";
        }
        return "redirect:/attendance";
    }

    @PostMapping("/update/{id}")
    public String updateAttendance(@PathVariable Long id, @ModelAttribute Attendance attendance, Model model) {
        try {
            attendance.setId(id);
            attendanceService.saveAttendance(attendance);
            return "redirect:/attendance";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при обновлении: " + e.getMessage());
            model.addAttribute("attendanceList", attendanceService.getAllAttendance());
            model.addAttribute("totalRecords", attendanceService.getTotalRecords());
            model.addAttribute("statusStats", attendanceService.getStatusStatistics());
            return "attendance";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return "redirect:/attendance";
    }

    @GetMapping("/search")
    public String searchAttendance(@RequestParam String name, Model model) {
        model.addAttribute("attendanceList", attendanceService.searchByName(name));
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("totalRecords", attendanceService.getTotalRecords());
        model.addAttribute("statusStats", attendanceService.getStatusStatistics());
        model.addAttribute("searchQuery", name);
        return "attendance";
    }
}