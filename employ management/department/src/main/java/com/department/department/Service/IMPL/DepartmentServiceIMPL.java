package com.department.department.Service.IMPL;

import com.department.department.DTO.DepartmentDTO;
import com.department.department.Repository.DepartmentRepository;
import com.department.department.Service.DepartmentService;
import com.department.department.entity.Department;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DepartmentServiceIMPL implements DepartmentService {

//    @Autowired
//    private DepartmentRepository departmentRepository;
//    mekata smana karmayak thami yata thiyenne

    private DepartmentRepository departmentRepository;

//    public DepartmentServiceIMPL(DepartmentRepository departmentRepository) {
//        this.departmentRepository = departmentRepository;
//    }
//    All args constructor damoth meka authouma watenawa ekai meka ain kalla thiyenne

    @Override
    public DepartmentDTO saveDepartment(DepartmentDTO departmentDTO) {

        Department department = new Department(
                departmentDTO.getId(),
                departmentDTO.getDepartmentName(),
                departmentDTO.getDepartmentDescription(),
                departmentDTO.getDepartmentcode()
        );

       Department saveDepartment = departmentRepository.save(department);

       DepartmentDTO departmentDTO1 = new DepartmentDTO(
                saveDepartment.getId(),
                saveDepartment.getDepartmentName(),
                saveDepartment.getDepartmentDescription(),
                saveDepartment.getDepartmentcode()

       );
        return departmentDTO1;
    }

    @Override
    public DepartmentDTO getDepartmentByCode(String departmentCode) {
        Department departmetn =departmentRepository.findByDepartmentcode(departmentCode);
        DepartmentDTO departmentDTO = new DepartmentDTO(
                departmetn.getId(),
                departmetn.getDepartmentName(),
                departmetn.getDepartmentDescription(),
                departmetn.getDepartmentcode()
        );
        return departmentDTO ;
    }
}
