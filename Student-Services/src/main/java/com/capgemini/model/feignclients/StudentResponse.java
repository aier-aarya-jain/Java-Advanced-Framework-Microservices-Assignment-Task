package com.capgemini.model.feignclients;

import com.capgemini.model.dto.ProjectDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {

    private Integer id;
    private String name;
    private String mailId;
    private Long contactNumber;
    private ProjectDto project;

}