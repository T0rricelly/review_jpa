package com.jpa.LearnJpa.web.controller;

import com.jpa.LearnJpa.persistence.entity.PizzaEntity;
import com.jpa.LearnJpa.service.PizzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.ResourceUrlProvider;

import java.util.List;

@RestController
@RequestMapping("/api/pizza")
public class PizzaController {
    // Inyectar pizzaService

    private final PizzaService pizzaService;
    private final ResourceUrlProvider resourceUrlProvider;

    @Autowired
    public PizzaController(PizzaService pizzaService, ResourceUrlProvider resourceUrlProvider) {
        this.pizzaService = pizzaService;
        this.resourceUrlProvider = resourceUrlProvider;
    }

    // Obtener todas las pizzas
    @GetMapping
    public ResponseEntity<List<PizzaEntity>> getAll() {
        return ResponseEntity.ok(this.pizzaService.getAll());
    }

    // Obtener pizza por id
    @GetMapping("/{id}")
    public ResponseEntity<PizzaEntity> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(this.pizzaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PizzaEntity> add(@RequestBody PizzaEntity pizza) {
        if (pizza.getIdPizza() == null || !this.pizzaService.exist(pizza.getIdPizza())) {
            return ResponseEntity.status(HttpStatus.CREATED).body(this.pizzaService.save(pizza));
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping
    public ResponseEntity<PizzaEntity> update(@RequestBody PizzaEntity pizza){
        if (pizza.getIdPizza() != null && this.pizzaService.exist(pizza.getIdPizza()) ){
            return ResponseEntity.ok(this.pizzaService.save(pizza));
        }
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        if(this.pizzaService.exist(id)){
            this.pizzaService.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
