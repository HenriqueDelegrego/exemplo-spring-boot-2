package com.delegrego.exemplo_spring_boot_2.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.delegrego.exemplo_spring_boot_2.security.FuncionarioRole;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "funcionario")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class FuncionarioEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFuncionario;

	@Column(name = "nome", length = 100, nullable = false)
	private String nome;

	@Column(name = "cpf", length = 11, nullable = false, unique = true)
	private String cpf;

	@Column(name = "email", length = 100, nullable = false, unique = true)
	private String email;

	@Column(name = "senha", length = 100, nullable = false)
	private String senha;

	@Column(name = "data_nascimento", nullable = false)
	private LocalDate dataNascimento;

	@Column(name = "salario", precision = 10, scale = 2)
	private BigDecimal salario;

	@Column(name = "url_imagem", columnDefinition = "TEXT", nullable = false)
	private String urlImagem;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private FuncionarioRole role;

	@Embedded
	private EnderecoEntity endereco;

	@ManyToOne

	@JoinColumn(name = "id_departamento", referencedColumnName = "id_departamento", nullable = false)
	private DepartamentoEntity departamento;

	@ManyToOne
	@JoinColumn(name = "criado_por")
	private FuncionarioEntity criadoPor;

}
