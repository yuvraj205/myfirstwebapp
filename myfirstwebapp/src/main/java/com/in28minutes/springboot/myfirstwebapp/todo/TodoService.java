package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service
public class TodoService {
    private static List<Todo> todos = new ArrayList<>();
    private static int todoCount=0;

    static
    {
        todos.add(new Todo("learn aws", false, ++todoCount, LocalDate.now().plusYears(1),"in 28 minutes"));
        todos.add(new Todo("learn Devops", false,++todoCount, LocalDate.now().plusYears(2),"in 28 minutes"));
        todos.add(new Todo("learn full stack development", false,++todoCount, LocalDate.now().plusYears(3),"in 28 minutes"));
    }

    public List<Todo> findByUsername(String username)
    {
        Predicate<? super Todo> predicate= todo->todo.getUsername().equalsIgnoreCase(username);
        return todos.stream().filter(predicate).toList();
    }

    public void addTodo(String username,String description,LocalDate tragetedDate,boolean done)
    {
        Todo todo=new Todo(description,done,++todoCount,tragetedDate,username);
        todos.add(todo);
    }

    public void deleteById(int id)
    {
        Predicate<? super Todo> predicate= todo->todo.getId()==id;
        todos.removeIf(predicate);
    }

        public Todo findById(int id)
    {
        Todo todo1 = todos.stream().filter(todo->todo.getId()==id).findFirst().get();
        return todo1;
    }

    public void updateTodo(@Valid Todo todo)
    {
        deleteById(todo.getId());
        todos.add(todo);
    }

}
