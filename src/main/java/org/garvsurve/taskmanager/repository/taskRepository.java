package org.garvsurve.taskmanager.repository;

import org.garvsurve.taskmanager.entity.taskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface taskRepository extends JpaRepository<taskEntity, Long> {
}
