package com.todo.todo1.Controller;

import com.todo.todo1.Service.TaskService;
import com.todo.todo1.model.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {

        this.taskService = taskService;
    }

    @GetMapping("/")
    public String getTasks(Model model) {
        List<Task> tasks = taskService.getAllTask(); // Fetch all tasks
        model.addAttribute("tasks", tasks);           // Add to model
        return "tasks";
    }
    @PostMapping("/")
    public String createTasks(@RequestParam String title) {
        taskService.createTask(title); // Fetch all tasks
                 // Add to model
        return "redirect:/";
    }
    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
       taskService.deleteTask(id);           // Add to model
        return "redirect:/";
    }
    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) {
        taskService.toggleTask(id);           // Add to model
        return "redirect:/";
    }

}
