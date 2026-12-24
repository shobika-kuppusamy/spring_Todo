package com.example.todo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo.Repository.TodoRepository;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
@Service
public class TodoServiceImplementation implements TodoService {
    private final TodoRepository todoRepository;

    public TodoServiceImplementation(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    public TodoModel postTodo(TodoRequest request) {
        // Implementation for creating a new todo item
        TodoModel todo = new TodoModel();
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null ? request.completed() : false);
        return todoRepository.save(todo);
    }
    
    @Override
    public List<TodoModel> getAllTodo(){
    	return todoRepository.findAll();
    }
    
    @Override
    public TodoModel getTodoById(Long id) {
    	return todoRepository.findById(id).orElseThrow(
    			()-> new ResponseStatusException(
    					HttpStatus.NOT_FOUND,
    					"Data not Found")
    			);
    }
    
    @Override
    public TodoModel updateTodo(Long id,TodoRequest request) {
    	//combing get todo by id and post todo
    	TodoModel todo=getTodoById(id);
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null ? request.completed() : false);
        return todoRepository.save(todo);
    }
    //delete
    public void deleteTodo(Long id) {
    	todoRepository.deleteById(id);
    }
    
    
}
             