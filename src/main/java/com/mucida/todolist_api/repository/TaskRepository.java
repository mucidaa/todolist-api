package com.mucida.todolist_api.repository;

import com.mucida.todolist_api.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCompleted(Boolean completed);
    List<Task> findByTitleContainingIgnoreCase(String title);
}
