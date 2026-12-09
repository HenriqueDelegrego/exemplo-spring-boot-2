package com.delegrego.exemplo_spring_boot_2.dto.departamento.response;

public record DepartamentoDetailsResponse(

		Long idDepartamento,

		String nmDepartamento,
		
		long quantidadeFuncionarios
) {}
