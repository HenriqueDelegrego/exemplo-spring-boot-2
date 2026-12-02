package com.delegrego.exemplo_spring_boot_2.dto.funcionario.response;

import jakarta.validation.constraints.NotBlank;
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
public class FuncionarioListResponse {

	private Long id;

	private String nome;

	private String email;

	private String urlImagem;

	private String role;

	private String departamento;

}
