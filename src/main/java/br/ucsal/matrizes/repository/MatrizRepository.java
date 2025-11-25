package br.ucsal.matrizes.repository;

import br.ucsal.matrizes.model.Matriz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatrizRepository extends JpaRepository<Matriz, Long> {
        List<Matriz> findCursoById(Long id);
}
