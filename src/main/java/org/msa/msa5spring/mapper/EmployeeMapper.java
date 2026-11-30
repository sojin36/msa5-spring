package org.msa.msa5spring.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.msa.msa5spring.entity.Employee;

import java.util.List;

// @Mapper : 스프링아, 이 인터페이스를 MyBatis와 연결해 줘!
@Mapper
public interface EmployeeMapper {
        List<Employee> pagination(
                @Param("offset") int offset,
                @Param("size") int size
        );

        // 직원 한 명을 번호로 찾는 기능
        Employee findBy(@Param("empId") Long id);
}

