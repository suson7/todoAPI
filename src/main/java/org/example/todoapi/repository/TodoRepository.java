package org.example.todoapi.repository;

import jakarta.transaction.Transactional;
import org.example.todoapi.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;



public interface TodoRepository extends JpaRepository<Todo, Long> {

    List<Todo> findByUser_UsernameOrderByCreatedAtDesc(String username);

    List<Todo> findByUser_UsernameAndCompletedOrderByCreatedAtDesc(
            String username, boolean completed);

    Optional<Todo> findByIdAndUser_Username(Long id, String username);

    @Transactional
    long deleteByIdAndUser_Username(Long id, String username);

}