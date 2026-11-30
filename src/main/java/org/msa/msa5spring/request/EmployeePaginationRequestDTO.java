package org.msa.msa5spring.request;

public record EmployeePaginationRequestDTO(
        Long page,
        Long limit
) {

}
