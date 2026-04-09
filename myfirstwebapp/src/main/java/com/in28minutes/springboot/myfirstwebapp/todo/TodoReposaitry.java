package com.in28minutes.springboot.myfirstwebapp.todo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface TodoReposaitry extends JpaRepository<Todo, Integer>
{

    public List<Todo> findByUsername(String username);
}
