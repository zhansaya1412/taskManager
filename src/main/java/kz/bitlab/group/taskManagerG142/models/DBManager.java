package kz.bitlab.group.taskManagerG142.models;

import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DBManager {
    private static int id = 0;

    @Getter
    private static List<Task> tasks;

    static {
        tasks = new ArrayList<>();
        Task task1 = new Task(id++, "Do homework", "task", LocalDate.of(2025, 1, 6),false);
        tasks.add(task1);
        tasks.add(new Task(id++, "Clean house", "task", LocalDate.of(2025, 12, 30), false));
        tasks.add(new Task(id++, "Clean house",  "task", LocalDate.of(2025, 12, 30),false));
        tasks.add(new Task(id++, "homework", "task", LocalDate.of(2015, 9, 25), false));
        tasks.add(new Task(id++, "homework2", "task", LocalDate.of(2015, 9, 30), false));
        tasks.add(new Task(id++, "homework3",   "task", LocalDate.of(2015, 9, 30), true));
        tasks.add(new Task(id++, "homework4", "task",LocalDate.of(2015, 9, 30), false));
    }

    public static void addTask(Task task) {
        task.setId(id);
        tasks.add(task);
        id++;
    }

    public static Task getTask(int id) {
        return tasks.stream().filter(task -> task.getId()==id).findFirst().
                orElse(null);
    }

//    public static void deleteTask(Long id) {
//        for (Task task: tasks) {
//            if (Objects.equals(task.getId(), id)) {
//                tasks.remove(task);
//            }
//        }
//    }

    public static void deleteTask(int id) {
        tasks.remove(tasks.get(id));
    }
}
