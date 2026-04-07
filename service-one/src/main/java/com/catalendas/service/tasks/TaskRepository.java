package com.catalendas.service.tasks;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("SELECT t FROM Task t WHERE t.dueDate <= :deadline AND t.notified = FALSE")
    List<TaskEntity> findDueTasksWithinDeadLine(LocalDateTime deadline);

}
