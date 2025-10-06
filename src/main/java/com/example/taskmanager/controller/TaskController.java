package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class TaskController {

    private final Map<Long, Task> tasks = new HashMap<>();
    private Long counter = 1L;

    @GetMapping("/")
    public String home() {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks.values());
        return "tasks/list";
    }

    @GetMapping("/tasks/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "tasks/new";
    }

    @PostMapping("/tasks")
    public String createTask(@ModelAttribute Task task) {
        task.setId(counter++);
        tasks.put(task.getId(), task);
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/{id}")
    public String viewTask(@PathVariable Long id, Model model) {
        Task task = tasks.get(id);
        model.addAttribute("task", task);
        return "tasks/details";
    }

    @GetMapping("/tasks/{id}/edit")
    public String editTaskForm(@PathVariable Long id, Model model) {
        Task task = tasks.get(id);
        model.addAttribute("task", task);
        return "tasks/edit";
    }

    @PostMapping("/tasks/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task task) {
        task.setId(id);
        tasks.put(id, task);
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        tasks.remove(id);
        return "redirect:/tasks";
    }
}
