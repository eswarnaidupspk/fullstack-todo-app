
package com.example.todo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;

@RestController
@CrossOrigin
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoRepository repo;

    public TodoController(TodoRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<Todo> all(){
        return repo.findAll();
    }

    @PostMapping
    public Todo create(@RequestBody Todo todo){
        return repo.save(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id,@RequestBody Todo t){
        Todo todo = repo.findById(id).orElseThrow();
        todo.setTitle(t.getTitle());
        todo.setCompleted(t.isCompleted());
        return repo.save(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }
}
