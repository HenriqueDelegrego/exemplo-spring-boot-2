package com.delegrego.exemplo_spring_boot_2.dto.departamento.response;

import java.util.List;

import com.delegrego.exemplo_spring_boot_2.dto.funcionario.response.FuncionarioListResponse;

public record DepartamentoDetailsResponse(

		DepartamentoListResponse departamento,

		List<FuncionarioListResponse> funcionarios,

		int quantidadeFuncionarios

) {}
