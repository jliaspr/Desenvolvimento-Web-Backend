package com.example.exemplo1.controller;

import com.example.exemplo1.dto.LivroDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final ArrayList<LivroDto> livros = new ArrayList<>();
    private int nextId = 1;

    @PostMapping
    public ResponseEntity<LivroDto> criarLivro(@RequestBody LivroDto livroDto) {
        LivroDto novoLivro = new LivroDto(nextId++, livroDto.getTitulo(), livroDto.getPaginas());
        livros.add(novoLivro);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoLivro);
    }

    @GetMapping
    public ResponseEntity<List<LivroDto>> listarLivros() {
        return ResponseEntity.ok(livros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroDto> buscarLivroPorId(@PathVariable int id) {
        for (LivroDto livro : livros) {
            if (livro.getId() == id) {
                return ResponseEntity.ok(livro);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroDto> atualizarLivro(
            @PathVariable int id,
            @RequestBody LivroDto livroDto) {

        for (int i = 0; i < livros.size(); i++) {
            LivroDto livroAtual = livros.get(i);

            if (livroAtual.getId() == id) {
                LivroDto livroAtualizado = new LivroDto(id, livroDto.getTitulo(), livroDto.getPaginas());
                livros.set(i, livroAtualizado);
                return ResponseEntity.ok(livroAtualizado);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable int id) {
        boolean removido = livros.removeIf(livro -> livro.getId() == id);

        if (removido) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
