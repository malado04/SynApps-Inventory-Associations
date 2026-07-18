package com.synapps.inventory.associations.service;

import com.synapps.inventory.associations.model.Produit;
import com.synapps.inventory.associations.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {
    public final ProduitRepository repository;


    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    public Produit saveProduit(Produit produit){
        if (produit.getPrix() < 0){
            throw new IllegalArgumentException("Le prix ne peut etre négatif");
        }
        return repository.save(produit);
    }

    public List<Produit> getAllProduits(){
        return repository.findAll();
    }

    public Optional<Produit> getProduitById(Long id){
        return repository.findById(id);
    }
    public void deleteProduit(Long id){
        repository.deleteById(id);
    }
}
