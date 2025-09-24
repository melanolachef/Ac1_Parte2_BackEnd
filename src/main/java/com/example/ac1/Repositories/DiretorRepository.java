package com.example.ac1.Repositories;

import com.example.ac1.models.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiretorRepository extends JpaRepository<Diretor, Long> {
    
    
    List<Diretor> findByNomeStartingWithIgnoreCase(String nome);
    
    
    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    Optional<Diretor> findByIdWithFilmes(@Param("id") Long id);
}