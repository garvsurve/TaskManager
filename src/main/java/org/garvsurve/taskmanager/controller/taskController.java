package org.garvsurve.taskmanager.controller;

import org.garvsurve.taskmanager.dto.taskDto;
import org.garvsurve.taskmanager.entity.taskEntity;
import org.garvsurve.taskmanager.service.taskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class taskController {
    @Autowired
    private taskService taskService;

    @PostMapping
    public taskEntity create(@RequestBody taskDto dto) {
        return taskService.create(dto);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @GetMapping
    public List<taskDto> getTasks() {
        return taskService.getTasks();
    }
}
