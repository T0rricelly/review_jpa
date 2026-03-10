package com.jpa.LearnJpa.service;

import com.jpa.LearnJpa.persistence.entity.PizzaEntity;
import com.jpa.LearnJpa.persistence.repository.PizzaRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class PizzaService {

    // Inyeccion de jdbcTemplate
    private final PizzaRepository pizzaRepository;

    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }
    // Obtener todas las pizzas
    public List<PizzaEntity> getAll(){
        return this.pizzaRepository.findAll();
    }

    // Obtener pizza por id
    public PizzaEntity findById(Integer id){
        return this.pizzaRepository.findById(id).orElse(null);
    }

    // Guardar pizza
    public PizzaEntity save( PizzaEntity pizza){
        return this.pizzaRepository.save(pizza);
    }

    public Boolean exist(Integer id){
        return this.pizzaRepository.existsById(id);
    }

    public void deleteById(Integer id){
        this.pizzaRepository.deleteById(id);
    }
}
