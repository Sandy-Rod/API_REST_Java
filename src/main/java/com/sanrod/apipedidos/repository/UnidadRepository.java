package com.sanrod.apipedidos.repository;

import com.sanrod.apipedidos.entity.Unidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnidadRepository extends JpaRepository<Unidad, String> {
}
