package com.catalendas.service.tasks;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final NotificationClient notificationClient;

    public TaskService(TaskRepository taskRepository, NotificationClient notificationClient) {
        this.taskRepository = taskRepository;
        this.notificationClient = notificationClient;
    }

    public void sendNotificationDueTasks() {

        LocalDateTime deadline = LocalDateTime.now().plusDays(1);

        List<TaskEntity> tasks = taskRepository.findDueTasksWithinDeadLine(deadline);
        for (TaskEntity task : tasks) {
            NotificationRequest notificationRequest = new NotificationRequest(
                    String.format("A tarefa %s está proxia do vencimento.", task.getTitle()),
                    task.getEmail()
            );

            notificationClient.sendNotification(notificationRequest);
            task.setNotified(true);
            taskRepository.save(task);
        }
    }
}
