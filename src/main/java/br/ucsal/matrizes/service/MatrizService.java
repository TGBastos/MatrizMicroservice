package br.ucsal.matrizes.service;

import br.ucsal.matrizes.dto.MatrizDTO;
import br.ucsal.matrizes.mapper.MatrizMapper;
import br.ucsal.matrizes.model.Matriz;
import br.ucsal.matrizes.repository.MatrizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatrizService {

    @Autowired
    private MatrizRepository matrizRepository;
    @Autowired
    private MatrizMapper matrizMapper;

    public MatrizDTO save(MatrizDTO matrizDTO){
        Matriz matriz = matrizMapper.toEntity(matrizDTO);
        Matriz matrizSalvo = matrizRepository.save(matriz);
        return matrizMapper.toDTO(matrizSalvo);
    }

    public List<Matriz> listar() {
        return matrizRepository.findAll();
    }

    public MatrizDTO findById(Long id) {
        Matriz matriz = matrizRepository.findById(id).orElseThrow(() -> new RuntimeException("Documento não encontrado"));
        return matrizMapper.toDTO(matriz);
    }

    public void delete (Long id) {matrizRepository.deleteById(id);
    }
}
