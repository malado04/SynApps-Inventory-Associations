package com.synapps.inventory.associations.controller;

import com.synapps.inventory.associations.model.Produit;
import com.synapps.inventory.associations.service.ProduitService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Produit> createdProduit(@RequestBody Produit produit){
        Produit nouveauProduit =service.saveProduit(produit);
        return new ResponseEntity<>(nouveauProduit, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Produit> getAll(){
        return service.getAllProduits();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getById(@PathVariable Long id){
        return service.getProduitById(id)
                .map(produit -> new ResponseEntity<>(produit, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produitModfie){
        return service.getProduitById(id)
                .map(produitExistant -> {
                    produitExistant.setNom(produitModfie.getNom());
                    produitExistant.setPrix(produitModfie.getPrix());
                    if (produitModfie.getCategorie() != null){
                        produitExistant.setCategorie(produitModfie.getCategorie());
                    }
                    Produit misAJour = service.saveProduit(produitExistant);
                    return new ResponseEntity<>(misAJour, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        try {
            service.deleteProduit(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}