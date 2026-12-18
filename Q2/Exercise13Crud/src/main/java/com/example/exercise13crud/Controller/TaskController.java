package com.example.exercise13crud.Controller;


import com.example.exercise13crud.Api.ApiResponse;
import com.example.exercise13crud.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();





    @GetMapping("/get")
    public ArrayList<Task> getTask() {

        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {

        tasks.add(task);

        return new ApiResponse("Task added successfully");
    }


    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        tasks.set(index, task);

        return new ApiResponse("updated successfully");

    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index) {
        tasks.remove(index);

        return new ApiResponse("Task deleted successfully");
    }

    @PutMapping("/update/status/{title}/{status}")
    public ApiResponse checkStatus(@PathVariable String title, @PathVariable boolean status) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTitle().equalsIgnoreCase(title)) {
                tasks.get(i).setStatus(status);

                return new ApiResponse("status edited successfully");
            }
        }

        return new ApiResponse("Task not found");
    }

    @GetMapping("/search-by-title/{title}")
    public Task searchTask(@PathVariable String title){

        for(int i=0;i<tasks.size();i++){
            if (tasks.get(i).getTitle().equalsIgnoreCase(title)){
                return tasks.get(i);
            }
        }
        return null;
    }


}// end class