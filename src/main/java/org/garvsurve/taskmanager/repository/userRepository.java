package org.garvsurve.taskmanager.repository;

import org.garvsurve.taskmanager.entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<userEntity, Long> {
}
