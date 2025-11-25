package br.ucsal.matrizes.mapper;

import br.ucsal.matrizes.dto.MatrizDTO;
import br.ucsal.matrizes.model.Matriz;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MatrizMapper {
    MatrizDTO toDTO(Matriz curso);
    Matriz toEntity (MatrizDTO cursoDTO);
}
