package br.com.api.usuario.usuario;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmailOrCpf(String email, String cpf);

    Optional<Usuario> findByCpfAndNome(String cpf, String nome);
}
