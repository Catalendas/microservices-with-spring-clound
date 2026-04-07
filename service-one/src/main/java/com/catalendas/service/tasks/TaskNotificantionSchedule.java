package com.catalendas.service.tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskNotificantionSchedule {

    private final TaskService taskService;

    public TaskNotificantionSchedule(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 60)
    public void checkAndNotifyTak() {
        this.taskService.sendNotificationDueTasks();
    }

}
