package com.delegrego.exemplo_spring_boot_2.dto.funcionario.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.delegrego.exemplo_spring_boot_2.dto.departamento.response.DepartamentoListResponse;
import com.delegrego.exemplo_spring_boot_2.dto.endereco.response.EnderecoResponseDto;
import com.delegrego.exemplo_spring_boot_2.security.FuncionarioRole;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class FuncionarioResponseDto {

	private Long idFuncionario;

	private String nome;

	private String cpf;

	private String email;

	private LocalDate dataNascimento;

	private BigDecimal salario;

	private String urlImagem;

	private FuncionarioRole role;

	private EnderecoResponseDto endereco;

	private DepartamentoListResponse departamento;

	private String criadoPor;

}
