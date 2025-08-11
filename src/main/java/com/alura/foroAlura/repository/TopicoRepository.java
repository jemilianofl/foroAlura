package com.alura.foroAlura.repository;

import com.alura.foroAlura.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}