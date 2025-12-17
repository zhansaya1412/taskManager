package kz.bitlab.group.taskManagerG142.controllers;

import kz.bitlab.group.taskManagerG142.models.DBManager;
import kz.bitlab.group.taskManagerG142.models.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class TaskController {

    @GetMapping("/")
    public String getHomePage(Model model) {
        List<Task> tasks = DBManager.getTasks();
        model.addAttribute("tasks", tasks);
        return "home";
    }

    @PostMapping("/addTask")
    public String addTask(@RequestParam(name = "task_name") String task_name,
                          @RequestParam(name = "description") String description,
                          @RequestParam(name = "deadline") String deadline) {
        Task task = new Task();
        task.setName(task_name);
        task.setDescription(description);
        task.setDeadlineDate(LocalDate.parse(deadline));
        task.setCompleted(false);

        DBManager.addTask(task);
        return "redirect:/";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable(value = "id") int id,
                          Model model) {
        model.addAttribute("task", DBManager.getTask(id));
        return "details";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable(value = "id") int id) {
        DBManager.deleteTask(id);
        return "redirect:/";
    }
}
