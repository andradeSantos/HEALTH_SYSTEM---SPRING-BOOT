package com.dev.healthysystem.repository;

import com.dev.healthysystem.entity.Pacient;
import org.springframework.data.repository.CrudRepository;

public interface PacientRepository extends CrudRepository<Pacient, Long> {
}
