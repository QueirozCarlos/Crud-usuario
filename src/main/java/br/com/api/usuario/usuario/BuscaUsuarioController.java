package br.com.api.usuario.usuario;

import br.com.api.usuario.exception.UsuarioJaCadastradoException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BuscaUsuarioController {

    private final UsuarioRepository usuarioRepository;

    public BuscaUsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("usuario/{id}")
    public UsuarioResponse busca(@PathVariable long id) {
        return usuarioRepository
                .findById(id)
                .map(UsuarioResponse::new)
                .orElseThrow(()->
                        new UsuarioJaCadastradoException(
                                "Usuario %s encontrado no sistema".formatted(id)));
    }
}
