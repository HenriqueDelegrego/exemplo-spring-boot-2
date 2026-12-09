package com.delegrego.exemplo_spring_boot_2.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.delegrego.exemplo_spring_boot_2.entity.FuncionarioEntity;

public interface FuncionarioRepository extends JpaRepository<FuncionarioEntity, Long> {

	@Query("""
			SELECT f FROM FuncionarioEntity f
			WHERE f.departamento.idDepartamento = :idDepartamento
			  AND (LOWER(f.nome) LIKE LOWER(CONCAT('%', :pesquisa, '%'))
			    OR LOWER(f.email) LIKE LOWER(CONCAT('%', :pesquisa, '%'))
			    OR f.cpf LIKE CONCAT('%', :pesquisa, '%'))
			""")
	List<FuncionarioEntity> pesquisarPorDepartamento(@Param("idDepartamento") Long idDepartamento,
			@Param("pesquisa") String pesquisa);

	List<FuncionarioEntity> findByNomeContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCpfContaining(String nome,
			String email, String cpf);

	List<FuncionarioEntity> findByDepartamentoIdDepartamento(Long idDepartamento);

	Optional<FuncionarioEntity> findByEmail(String email);

	long countByDepartamentoIdDepartamento(Long idDepartamento);

	boolean existsByEmail(String email);

	boolean existsByCpf(String cpf);

	boolean existsByCpfAndIdFuncionarioNot(String cpf, Long id);

	boolean existsByEmailAndIdFuncionarioNot(String email, Long id);

	boolean existsByDepartamentoIdDepartamento(Long id);
}
