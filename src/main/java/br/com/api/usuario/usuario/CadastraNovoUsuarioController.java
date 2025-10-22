package br.com.api.usuario.usuario;

import br.com.api.usuario.exception.UsuarioJaCadastradoException;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CadastraNovoUsuarioController {

    private final UsuarioRepository repository;

    public CadastraNovoUsuarioController(UsuarioRepository repository) {
        this.repository = repository;
    }

    @PostMapping("usuario")
    public String cria(@RequestBody @Valid NovoUsuarioRequest request){

        if (repository.existsByEmailOrCpf(request.getEmail(), request.getCpf())){
            throw new UsuarioJaCadastradoException("CPF ou Email já cadastrado no sistema!");
        }

        var novoUsuario = request.requestToEntity();

        repository.save(novoUsuario);

        return "Usuario Criado com sucesso!";
    }
}
