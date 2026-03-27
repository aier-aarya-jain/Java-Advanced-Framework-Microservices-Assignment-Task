package com.capgemini.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.capgemini.model.entity.Project;
import com.capgemini.model.service.ProjectService;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // Save single project
    @PostMapping
    public Project saveProject(@RequestBody Project project) {
        return projectService.saveProject(project);
    }

    // Save multiple projects
    @PostMapping("/batch")
    public List<Project> saveProjects(@RequestBody List<Project> projects) {
        return projectService.saveProjects(projects);
    }
    
    //  Get by ID
    @GetMapping("/{id}")
    public Project getProject(@PathVariable Long id) {
        return projectService.getProject(id);
    }
    
    //  Get all
    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

   
}
