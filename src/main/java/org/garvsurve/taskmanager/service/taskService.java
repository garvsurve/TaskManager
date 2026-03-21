package org.garvsurve.taskmanager.service;


import org.garvsurve.taskmanager.dto.taskDto;

import org.garvsurve.taskmanager.entity.taskEntity;

import org.garvsurve.taskmanager.repository.taskRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class taskService {
    @Autowired
    private taskRepository taskRepository;






    public taskEntity create (taskDto dto){
        taskEntity task = new taskEntity();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());

        return taskRepository.save(task);
    }

    public List<taskDto> getTasks(){
        return taskRepository.findAll()
                .stream()
                .map(task -> new taskDto(
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus()
                ))
                .toList();
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }
}
