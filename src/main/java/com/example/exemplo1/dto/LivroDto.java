package com.example.exemplo1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LivroDto {
    private int id;
    private String titulo;
    private int paginas;
}
