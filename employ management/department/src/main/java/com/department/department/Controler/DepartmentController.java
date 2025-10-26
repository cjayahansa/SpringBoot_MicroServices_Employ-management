package com.department.department.Controler;

import com.department.department.DTO.DepartmentDTO;
import com.department.department.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    @PostMapping
    public ResponseEntity<DepartmentDTO> saveDepartment(@RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO savedDepartment = departmentService.saveDepartment(departmentDTO);
        return ResponseEntity.ok(savedDepartment);
    }


    @GetMapping("{departmentcode}")
    public ResponseEntity<DepartmentDTO> getDepartmentByCode(@PathVariable(value = "departmentcode") String departmentcode) {
        DepartmentDTO departmentDTO = departmentService.getDepartmentByCode(departmentcode);
        return ResponseEntity.ok(departmentDTO);
    }


}
