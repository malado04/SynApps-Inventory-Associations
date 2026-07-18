package com.synapps.inventory.associations.controller;

import com.synapps.inventory.associations.model.Categorie;
import com.synapps.inventory.associations.service.CategorieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategorieController {
    private final CategorieService service;

    public CategorieController(CategorieService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Categorie> create(@RequestBody Categorie categorie){
        return new ResponseEntity<>(service.saveCategorie(categorie), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Categorie> getAll(){
        return service.getAllCategorie();
    }
}