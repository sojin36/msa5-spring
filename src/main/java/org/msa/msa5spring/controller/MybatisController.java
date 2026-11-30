package org.msa.msa5spring.controller;

import org.msa.msa5spring.entity.Employee;
import org.msa.msa5spring.mapper.EmployeeMapper;
import org.msa.msa5spring.response.GlobalResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api/mybatis")
public class MybatisController {
//    생성자를 통해서 외부로부터 주입받아 사용하는 방법 : DI
    private final EmployeeMapper employeeMapper;

    public MybatisController(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

//    @GetMapping("/employees")
//    public ResponseEntity<GlobalResponseDTO<List<Employee>>> employeesIndex(){
//        List<Employee> result = employeeMapper.pagination();
//
//        return ResponseEntity.status(HttpStatus.OK).body(
//                new GlobalResponseDTO<>("00", "정상처리", result)
//        );
//    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<GlobalResponseDTO<Employee>> show(@PathVariable Long id){
        Employee result = employeeMapper.findBy(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                new GlobalResponseDTO<>("00", "정상처리", result)
        );
    }

    @GetMapping("/employees")
    public ResponseEntity<GlobalResponseDTO<List<Employee>>> employees(
            // @RequestParam : URL에 적힌 값 가져오라는 뜻
            // defaultValue = "1" : 손님이 페이지 번호를 안 적으면 기본 1페이지 보여주기
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size
    ){

        int offset = (page-1) * size;

        // 여기서부터 Mapper등장
        // ? 왜 그냥 SQL을 Controller에 작성하지 않고 Mapper를 사용하는 걸까?
        // Controller는 주문받는 역할에 집중하고,
        // SQL은 데이터베이스에 전달하는 역할을 맡기려고 분리
        List<Employee> result = employeeMapper.pagination(offset,size);

        return ResponseEntity.status(HttpStatus.OK).body(
                new GlobalResponseDTO<>("00", "정상처리", result));
    }
}
