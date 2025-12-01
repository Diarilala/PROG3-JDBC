package agito.diarilala.todolist.service;

import agito.diarilala.todolist.dao.TodoDAO;
import agito.diarilala.todolist.entity.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

@Service
public class TodoService {

    private final TodoDAO todoDAO;

    @Autowired
    public TodoService(TodoDAO todoDAO) {
        this.todoDAO = todoDAO;
    }

//    public List<Todo> allTodos() {
//        return todoDAO.findAll();
//    };

//    public Todo getTodoById(int id) {
//        return todoDAO.findById(id);
//    };

    public Todo createTodo(Todo todo) {
        return todoDAO.insert(todo);
    };

//    public Todo deleteTodo(int id) {
//        return todoDAO.delete(id);
//    };


//    public List<Todo> getTodos(todoId) {
//        return List.of(
//
//        )
    }

    //Couche persistante pour les endpoints :
    //-GET: todos/ y compris les filtres comme: todos?status=done
//}
