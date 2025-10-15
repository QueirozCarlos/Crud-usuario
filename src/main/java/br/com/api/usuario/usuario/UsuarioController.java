package br.com.api.usuario.usuario;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    private final UsuarioRepository repository;

    public UsuarioController(UsuarioRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String cria(@RequestBody @Valid NovoUsuarioRequest request){

        if (repository.existsByEmailOrCpf(request.getEmail(), request.getCpf())){
            throw new UsuarioJaCadastradoException("CPF ou Email já cadastrado no sistema!");
        }

        var novoUsuario = request.requestToEntity();

        repository.save(novoUsuario);

        return "Criado com sucesso";
    }
}
