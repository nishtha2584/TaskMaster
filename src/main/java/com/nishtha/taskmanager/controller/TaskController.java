package com.nishtha.taskmanager.controller;

import com.nishtha.taskmanager.model.Task;
import com.nishtha.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String viewTasks(Model model) {
        model.addAttribute("tasks", repository.findAll());
        model.addAttribute("newTask", new Task());
        return "tasks";
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task) {
        repository.save(task);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable Long id) {
        Task task = repository.findById(id).orElseThrow();
        task.setCompleted(!task.isCompleted());
        repository.save(task);
        return "redirect:/";
    }
}
