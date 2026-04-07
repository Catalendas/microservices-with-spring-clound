package com.catalendas.service.tasks;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping
    public ResponseEntity<TaskEntity> create(@RequestBody TaskRequest taskRequest) {

        TaskEntity taskEntity = new TaskEntity(taskRequest);
        taskRepository.save(taskEntity);
        return ResponseEntity.ok(taskEntity);
    }

}
