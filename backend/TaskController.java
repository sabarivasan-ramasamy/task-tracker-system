package com.tasktracker.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @GetMapping("/list")
    public String listTasks() {
        return "List of all tasks (mock data)";
    }

    @PostMapping("/add")
    public String addTask(@RequestBody String task) {
        return "Task added successfully!";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable String id) {
        return "Task with ID " + id + " deleted.";
    }
}
