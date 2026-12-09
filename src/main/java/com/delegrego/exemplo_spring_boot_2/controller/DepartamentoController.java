package com.delegrego.exemplo_spring_boot_2.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.delegrego.exemplo_spring_boot_2.dto.departamento.request.DepartamentoRequestDto;
import com.delegrego.exemplo_spring_boot_2.dto.departamento.response.DepartamentoDetailsResponse;
import com.delegrego.exemplo_spring_boot_2.dto.departamento.response.DepartamentoListResponse;
import com.delegrego.exemplo_spring_boot_2.entity.DepartamentoEntity;
import com.delegrego.exemplo_spring_boot_2.service.DepartamentoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/departamentos")
@CrossOrigin
@RequiredArgsConstructor
public class DepartamentoController {

	private final DepartamentoService servico;

	@GetMapping
	public ResponseEntity<List<DepartamentoListResponse>> listarDepartamentos(
			@RequestParam(required = false) String pesquisa) {
		return ResponseEntity.status(HttpStatus.OK).body(servico.listarDepartamentos(pesquisa));
	}

	@GetMapping("/{id}")
	public ResponseEntity<DepartamentoDetailsResponse> obterDepartamentoPorId(@PathVariable Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(servico.obterDepartamentoPorId(id));
	}

	@PostMapping
	public ResponseEntity<DepartamentoEntity> cadastrarDepartamento(
			@Valid @RequestBody DepartamentoRequestDto departamentoDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(servico.cadastrarDepartamento(departamentoDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<DepartamentoEntity> atualizarDepartamento(@PathVariable Long id,
			@Valid @RequestBody DepartamentoRequestDto departamentoDto) {
		return ResponseEntity.status(HttpStatus.OK).body(servico.atualizarDepartamento(id, departamentoDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarDepartamento(@PathVariable Long id) {
		servico.deletarDepartamento(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

}
