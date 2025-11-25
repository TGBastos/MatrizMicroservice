package br.ucsal.matrizes.controller;

import br.ucsal.matrizes.dto.MatrizDTO;
import br.ucsal.matrizes.model.Matriz;
import br.ucsal.matrizes.service.MatrizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriz")
public class MatrizController {

    @Autowired
    private MatrizService service;

    @PostMapping
    public ResponseEntity<MatrizDTO> save(@RequestBody MatrizDTO matriz){
        return ResponseEntity.ok(service.save(matriz));
    }

    @GetMapping
    public List<Matriz> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public MatrizDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
