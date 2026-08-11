package com.example.exemplo1.controller;

import com.example.exemplo1.dto.UsuarioDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/usuario")
public class ExemploParametrosController {

    @GetMapping("/request-param")
    public UsuarioDto getUsuarioRequestParam(
            @RequestParam String nome,
            @RequestParam String email,
            @RequestParam String senha) {
        return new UsuarioDto(nome, email, senha);
    }

    @GetMapping("/path-variable/{nome}/{email}/{senha}")
    public UsuarioDto getUsuarioPathVariable(
            @PathVariable String nome,
            @PathVariable String email,
            @PathVariable String senha) {
        return new UsuarioDto(nome, email, senha);
    }

    @PostMapping("/request-body")
    public UsuarioDto getUsuarioRequestBody(@RequestBody UsuarioDto usuarioDto) {
        return usuarioDto;
    }
}
