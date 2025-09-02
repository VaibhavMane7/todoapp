package com.todo.todoapp.controller;

import com.todo.todoapp.services.TaskServices;
import org.springframework.stereotype.Controller;

@Controller
public class Taskcontroller {
    private final TaskServices taskServices;

    public Taskcontroller(TaskServices taskServices) {
        this.taskServices = taskServices;
    }
    public String getTasks(){
        List<Tasks> tasks = taskServices.getAllTasks();
    }
}
