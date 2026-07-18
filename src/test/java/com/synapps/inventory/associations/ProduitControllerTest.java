package com.synapps.inventory.associations;

import com.synapps.inventory.associations.model.Produit;
import com.synapps.inventory.associations.repository.ProduitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProduitControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ProduitRepository produitRepository;

    @BeforeEach
    public void setUp(){
        produitRepository.deleteAll();
            Produit ordinateur =  new Produit();
            ordinateur.setNom("Ordinateur");
            produitRepository.save(ordinateur);

    }

    @Test
    public void testGetProduitExistant_ShouldReturn200Ok() throws Exception{
        mockMvc.perform(get("/api/produits/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Ordinateur"));
    }

    @Test
    public void testGetProduitInexistant_ShouldReturn404NotFound() throws Exception{
        mockMvc.perform(get("/api/produits/99")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}