package com.example.todo.Service;

import java.util.List;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

public interface TodoService {
     //to create
    TodoModel postTodo(TodoRequest request);
    
    //read
    List<TodoModel> getAllTodo();

    TodoModel getTodoById(Long id);

    TodoModel updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);
    
}
