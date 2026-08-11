package com.example.exemplo1.controller;

import com.example.exemplo1.dto.UsuarioDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @GetMapping("/generico")
    public UsuarioDto getUsuarioDto() {
        return new UsuarioDto("Julia", "email@email.com", "123456");
    }
}
