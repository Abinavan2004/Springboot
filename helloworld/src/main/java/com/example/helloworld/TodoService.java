package com.example.helloworld;

import com.example.helloworld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;
  // create or update we use "save"
    Todo createTodo(Todo todo)
    {
       return todoRepository.save(todo);
    }

     Todo getTodoById(long id) {
        return todoRepository.getReferenceById(id);
    }

    List<Todo> getAllTodoes()
    {
        return todoRepository.findAll();
    }

    void deleteTodo(Long id)
    {
        todoRepository.delete(getTodoById(id));
    }

    Todo updateTodo(Todo todo)
    {
        return todoRepository.save(todo);
    }

    Page<Todo>  paginated(int page, int size )
    {
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }
}
