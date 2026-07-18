package com.synapps.inventory.associations.service;

import com.synapps.inventory.associations.model.Categorie;
import com.synapps.inventory.associations.repository.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategorieService {
    private final CategorieRepository repository;

    public CategorieService(CategorieRepository repository) {
        this.repository = repository;
    }

    public Categorie saveCategorie(Categorie categorie){
        return repository.save(categorie);
    }

    public List<Categorie> getAllCategorie(){
        return repository.findAll();
    }

    public Optional<Categorie> getCategorieById(Long id){
        return repository.findById(id);
    }

    public void deletedCategorie(Long id){
        repository.deleteById(id);
    }
}