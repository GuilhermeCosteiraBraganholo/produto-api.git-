package com.gs.nextpath.repository;

import com.gs.nextpath.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    Page<Usuario> findByNivelIgnoreCase(String nivel, Pageable pageable);

    Page<Usuario> findByAreaInteresseIgnoreCase(String areaInteresse, Pageable pageable);
}
