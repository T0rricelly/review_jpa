package com.jpa.LearnJpa.persistence.repository;

import com.jpa.LearnJpa.persistence.entity.PizzaEntity;
import org.springframework.data.repository.ListCrudRepository;

public interface PizzaRepository extends ListCrudRepository<PizzaEntity, Integer> {
}
