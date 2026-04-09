package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.validation.Valid;

@Controller
@SessionAttributes("name")
public class TodoControllerJpa {

    private TodoReposaitry todoReposaitry;
    public TodoControllerJpa(TodoReposaitry todoReposaitry) {
    
        this.todoReposaitry=todoReposaitry;
    }


    @RequestMapping("list-todos")
    public String listAllTodos(ModelMap model)
    {   
        String username= getLoggedInUsername(model);
        List<Todo> todos = todoReposaitry.findByUsername(username);
        model.addAttribute("todos",todos);
        return "listTodos";
    }

    @RequestMapping(value="add-todo", method=RequestMethod.GET)
    public String showNewTodoPage(ModelMap model)
    {
        String name= getLoggedInUsername(model);
        Todo todo =new Todo(" ", false, 0,LocalDate.now().plusYears(1), name);
        model.put("todo",todo);
        return "todo";
    }
    @RequestMapping(value="add-todo" , method=RequestMethod.POST)
    public String addNewTodo(ModelMap model, @Valid Todo todo, BindingResult result)
    {
        if(result.hasErrors())
        {
            return "todo";
        }
        String name=getLoggedInUsername(model);
        todo.setUsername(name);
        todoReposaitry.save(todo);
     //  todoService.addTodo(name, todo.getDescription(), todo.getTargetedDate(), todo.isDone());

        return "redirect:list-todos";
    }
    @RequestMapping("delete-todo")
    public String deleteTodo(@RequestParam int id)
    {
        todoReposaitry.deleteById(id);
        //todoService.deleteById(id);
        return "redirect:list-todos";
    }

    @RequestMapping(value="update-todo",method=RequestMethod.GET)
    public String showUpdateTodoPage(@RequestParam int id, ModelMap model)
    {
        Todo todo= todoReposaitry.findById(id).get();
        model.addAttribute("todo",todo);
        return "todo";
    }
    @RequestMapping(value="update-todo" , method=RequestMethod.POST)
    public String updateTodo(ModelMap model, @Valid Todo todo, BindingResult result)
    {
        if(result.hasErrors())
        {
            return "todo";
        }
        String name=getLoggedInUsername(model);
        todo.setUsername(name);
        todoReposaitry.save(todo);
        //todoService.updateTodo(todo);

        return "redirect:list-todos";
    }

     private String getLoggedInUsername(ModelMap model)
     {
        Authentication authentication=
        SecurityContextHolder.getContext().getAuthentication();

        return authentication.getName();
     } 


}
