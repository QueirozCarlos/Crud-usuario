package br.com.api.usuario.usuario;

import br.com.api.usuario.exception.UsuarioNaoEncontradoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BuscaUsuarioByCpfController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("usuario")
    public UsuarioResponse getUserByCpf(@RequestParam("cpf") String cpf,
                                        @RequestParam("nome") String nome) {
        var possivelUsuario = usuarioRepository.findByCpfAndNome(cpf, nome);

        if (possivelUsuario.isEmpty()) {
            throw new UsuarioNaoEncontradoException("usuario nao encontrado pelo cpf %s".formatted(cpf));
        }
       var usuario = possivelUsuario.get();
        return new UsuarioResponse(usuario);
    }
}
