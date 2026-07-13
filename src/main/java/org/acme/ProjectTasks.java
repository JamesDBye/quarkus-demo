package org.acme;

public record ProjectTasks(
        Integer taskId,
        String taskDescription,
        boolean completed
) {}