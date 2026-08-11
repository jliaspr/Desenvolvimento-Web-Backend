package com.example.exemplo1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class UsuarioDto {
    private String nome;
    private String email;
    private String senha;
}
