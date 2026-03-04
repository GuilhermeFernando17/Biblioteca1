package com.example.biblioteca;

import com.example.biblioteca.model.Livro;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private List<Livro> livros = new ArrayList<>();
    private AtomicLong idCounter = new AtomicLong(1);

    public LivroController() {
        livros.add(new Livro(idCounter.getAndIncrement(), "Ruby", "Autor Exemplo", "Editora Exemplo", "1234567890", "Livro inicial"));
    }

    // LISTAR TODOS
    @GetMapping
    public List<Livro> listAll() {
        return livros;
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Livro findById(@PathVariable Long id) {
        return livros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // CRIAR
    @PostMapping
    public Livro create(@RequestBody Livro novoLivro) {
        // gera ID automático
        novoLivro.setId(idCounter.getAndIncrement());
        livros.add(novoLivro);
        return novoLivro;
    }

    // ATUALIZAR
    @PutMapping("/{id}")
    public Livro update(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
        for (Livro livro : livros) {
            if (livro.getId().equals(id)) {
                livro.setTitulo(livroAtualizado.getTitulo());
                livro.setAutor(livroAtualizado.getAutor());
                livro.setEditora(livroAtualizado.getEditora());
                livro.setIsbn(livroAtualizado.getIsbn());
                livro.setResumo(livroAtualizado.getResumo());
                return livro;
            }
        }
        return null;
    }

    // DELETAR
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        for (Livro livro : livros) {
            if (livro.getId().equals(id)) {
                livros.remove(livro);
                return "Livro removido com sucesso";
            }
        }
        return "Livro não encontrado";
    }

    // LISTAR POR AUTOR
    @GetMapping("/autor/{nome}")
    public List<Livro> findByAutor(@PathVariable String nome) {
        List<Livro> resultado = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.getAutor().equalsIgnoreCase(nome)) {
                resultado.add(livro);
            }
        }
        return resultado;
    }
}