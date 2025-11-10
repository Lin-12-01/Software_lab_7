package org.example.soft_l_3_2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private long counter = 0;

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        model.addAttribute("task", new Task());
        return "tasks";
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task) {
        counter++;
        task.setId(counter);
        tasks.add(task);
        return "redirect:/tasks";
    }

    @PostMapping("/update/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task updatedTask) {
        tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(task -> {
                    task.setName(updatedTask.getName());
                    task.setDeadlineDate(updatedTask.getDeadlineDate());
                    task.setDescription(updatedTask.getDescription());
                    task.setCompleted(updatedTask.isCompleted());
                });
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
        return "redirect:/tasks";
    }

    @GetMapping("/toggle/{id}")
    public String toggleCompleted(@PathVariable Long id) {
        tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(task -> task.setCompleted(!task.isCompleted()));
        return "redirect:/tasks";
    }
}
