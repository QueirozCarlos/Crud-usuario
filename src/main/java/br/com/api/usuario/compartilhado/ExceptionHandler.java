package br.com.api.usuario.compartilhado;

import br.com.api.usuario.usuario.UsuarioJaCadastradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(UsuarioJaCadastradoException.class)
    public ResponseEntity<?> usuarioJaCadastrado(UsuarioJaCadastradoException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
