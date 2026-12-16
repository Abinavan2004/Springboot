package com.example.helloworld;

import com.example.helloworld.models.Todo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static java.rmi.server.LogStream.log;


@RestController
@RequestMapping("API/V1/Todo")
@Slf4j
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id) {

        try {
            Todo createdTodo = todoService.getTodoById(id);

            return new ResponseEntity<Todo>(createdTodo, HttpStatus.OK);

        } catch (RuntimeException exception) {
          log.error("here you got an Error");
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping
    ResponseEntity<List<Todo>> getAllTodoes() {
        return new ResponseEntity<List<Todo>>(todoService.getAllTodoes(),HttpStatus.OK);
    }
   /* @GetMapping
    public String getTodoWithRequestParms(@RequestParam("Todoid") long id)
    {
        return"return with idRequestParams " +id;
    }*/
    /*@GetMapping("/create")
    public String CreateAccount(@RequestParam("user") String username , @RequestParam("pass") String password)
    {
        return"created account with "+username +"password with"+password;
    }*/
    @PostMapping("/create")
    public ResponseEntity<Todo> create(@RequestBody Todo todo) {
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Todo> updateTodo(@RequestBody Todo todo)
    {
        return  new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> TodoDelete(@PathVariable Long id)
    {
        todoService.deleteTodo(id);
        return ResponseEntity.ok("delete successs fully");

    }
   @GetMapping("/page")
    public  ResponseEntity<Page<Todo>> showAll(@RequestParam int page , @RequestParam int size)
   {
       return new ResponseEntity<>(todoService.paginated(page, size),HttpStatus.OK) ;
   }

}
