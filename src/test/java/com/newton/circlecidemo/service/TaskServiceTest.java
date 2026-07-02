package com.newton.circlecidemo.service;

import com.newton.circlecidemo.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void createAssignsAnId() {
        Task task = taskService.create(new Task(null, "Learn CircleCI", false));

        assertNotNull(task.getId());
        assertEquals("Learn CircleCI", task.getTitle());
    }

    @Test
    void deleteByIdRemovesTask() {
        Task task = taskService.create(new Task(null, "Temp task", false));

        boolean deleted = taskService.deleteTask(task.getId());

        assertTrue(deleted);
        assertTrue(taskService.findById(task.getId()).isEmpty());
    }

    @Test
    void deleteByIdReturnsFalseWhenMissing() {
        assertFalse(taskService.deleteTask(123456L));
    }
}
