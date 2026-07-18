package com.synapps.inventory.associations.repository;

import com.synapps.inventory.associations.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}