package com.personal.portfolio;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository projects;

    public ProjectController(ProjectRepository projects) {
        this.projects = projects;
    }

    @GetMapping
    public List<Project> all() {
        return projects.findAll();
    }

    @GetMapping("/{id}")
    public Project get(@PathVariable Long id) {
        return projects.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Project create(@RequestBody Project project) {
        project.setCreatedAt(java.time.LocalDate.now());
        return projects.save(project);
    }

    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project input) {
        Project project = get(id);
        project.setTitle(input.getTitle());
        project.setCategory(input.getCategory());
        project.setDescription(input.getDescription());
        project.setUrl(input.getUrl());
        project.setImage(input.getImage());
        return projects.save(project);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        projects.delete(get(id));
    }
}