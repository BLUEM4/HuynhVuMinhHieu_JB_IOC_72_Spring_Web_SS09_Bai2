package com.ss09.hrm_system.controller;

import com.ss09.hrm_system.dto.ApiResponse;
import com.ss09.hrm_system.dto.DepartmentDTO;
import com.ss09.hrm_system.entity.Department;
import com.ss09.hrm_system.repository.DepartmentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostMapping
    public ResponseEntity<Department> createDepartment(@Valid @RequestBody DepartmentDTO dto) {
        Department department = new Department();
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());

        Department savedDepartment = departmentRepository.save(department);

        ApiResponse<Department> response = new ApiResponse<>(
                "SUCCESS",
                "Tạo phòng ban thành công",
                savedDepartment
        );

        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
    }
}