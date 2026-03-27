package com.capgemini.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.entity.Project;
import com.capgemini.model.repository.ProjectRepository;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    // Save single project
    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }

    // Save multiple projects
    public List<Project> saveProjects(List<Project> projects) {
        return projectRepository.saveAll(projects);
    }
    //Get project by ID
    public Project getProject(Long id) {
        return projectRepository.findById(id).orElse(null);
    }
    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}