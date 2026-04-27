package ra.edu.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.todoapp.model.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}