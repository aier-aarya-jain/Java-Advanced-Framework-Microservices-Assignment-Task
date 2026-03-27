package com.capgemini.model.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.capgemini.model.dto.ProjectDto;

@FeignClient(name = "project-service")
public interface ProjectFeignclient {
	@GetMapping("/projects/{id}")
    ProjectDto getProjectById(@PathVariable Integer id);

}
