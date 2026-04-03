package com.educore.registro.repository;
import com.educore.registro.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro,Long> {
    List<Registro> findByEstado(String estado);
}
