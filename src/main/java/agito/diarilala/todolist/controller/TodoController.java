package agito.diarilala.todolist.controller;

import agito.diarilala.todolist.entity.Todo;
import agito.diarilala.todolist.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {
    private final TodoService service;
    // Je laisse spring boot instancier le service quand il le faut (=injection de dependences)

    @Autowired
    public TodoController(TodoService service) {
        this.service = service;
    }

//    @GetMapping("/todos")
//    public List<Todo> allTodos() {
//        return service.allTodos();
//    };

//    @GetMapping("/todos/{todoId}")
//    public Todo getTodoById(@PathVariable int todoId) {
//        return service.getTodoById(todoId);
//    };

    @PostMapping("/todos")
    public Todo createTodo(@RequestBody Todo todo) {
        return service.createTodo(todo);
    };

//    @DeleteMapping("/todo/{todoId}")
//    public Todo deleteTodo(@PathVariable int todoId) {
//        return service.deleteTodo(todoId);
//    }
}
