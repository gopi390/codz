package com.edu.portal.controller;

import com.edu.portal.model.StudentProgress;
import com.edu.portal.repository.StudentProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class DashboardController {

    @Autowired
    private StudentProgressRepository progressRepository;

    @GetMapping
    public String viewDashboard(Model model) {
        List<StudentProgress> progressList = progressRepository.findByStudentId(1L);
        model.addAttribute("trackList", progressList);
        return "dashboard";
    }

    @PostMapping("/update-progress/{id}")
    public String updateProgress(@PathVariable Long id, @RequestParam("action") String action) {
        progressRepository.findById(id).ifPresent(progress -> {
            int current = progress.getModulesCompleted();
            int total = progress.getLearningPath().getTotalModules();
            
            if ("increment".equals(action) && current < total) {
                progress.setModulesCompleted(current + 1);
            } else if ("decrement".equals(action) && current > 0) {
                progress.setModulesCompleted(current - 1);
            }
            
            if (progress.getModulesCompleted() == total) {
                progress.setCurrentStatus("COMPLETED");
            } else {
                progress.setCurrentStatus("IN_PROGRESS");
            }
            progressRepository.save(progress);
        });
        return "redirect:/";
    }
}
