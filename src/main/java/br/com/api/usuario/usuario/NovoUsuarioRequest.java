package br.com.api.usuario.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;

@Getter
public class NovoUsuarioRequest {

    @NotBlank
    private String nome;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @CPF(message = "CPF INVÁLIDO")
    @Length(min = 11, max = 11)
    private String cpf;
    @NotBlank
    private String senha;
    @NotBlank
    @Length(min = 11, max = 11)
    private String telefone;

    public Usuario requestToEntity() {
        return new Usuario(nome, email, cpf, senha, telefone);
    }

    public boolean nomeNulo() {
        return this.nome == null || this.nome.equals("");
    }
}
