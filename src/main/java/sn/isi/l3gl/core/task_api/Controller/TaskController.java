package sn.isi.l3gl.core.task_api.Controller;

import sn.isi.l3gl.core.task_core.enumeration.Status;
import sn.isi.l3gl.core.task_core.entity.Task;
import org.springframework.web.bind.annotation.*;
import sn.isi.l3gl.core.task_core.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")

public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @GetMapping
    public List<Task> list() {
        return taskService.listTasks();
    }

    @PutMapping("/{id}/status")
    public Task update(@PathVariable Long id,
                       @RequestParam Status status) {
        return taskService.updateStatus(id, status);
    }

    @GetMapping("/done/count")
    public long countDone() {
        return taskService.countCompletedTasks();
    }
}
