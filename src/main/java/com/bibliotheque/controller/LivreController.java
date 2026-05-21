package com.bibliotheque.controller;

import com.bibliotheque.model.Livre;
import com.bibliotheque.service.LivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livres")
@CrossOrigin(origins = "*")
public class LivreController {

    @Autowired
    private LivreService livreService;

    @GetMapping
    public List<Livre> getTous() {
        return livreService.getTousLesLivres();
    }

    @GetMapping("/disponibles")
    public List<Livre> getDisponibles() {
        return livreService.getLivresDisponibles();
    }

    @GetMapping("/recherche")
    public List<Livre> rechercher(@RequestParam(required = false) String titre,
                                  @RequestParam(required = false) String auteur,
                                  @RequestParam(required = false) String categorie) {
        if (titre != null) return livreService.rechercherParTitre(titre);
        if (auteur != null) return livreService.rechercherParAuteur(auteur);
        if (categorie != null) return livreService.rechercherParCategorie(categorie);
        return livreService.getTousLesLivres();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> getParId(@PathVariable Long id) {
        return livreService.getLivreParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Livre ajouter(@RequestBody Livre livre) {
        return livreService.ajouter(livre);
    }

    @PutMapping("/{id}")
    public Livre modifier(@PathVariable Long id, @RequestBody Livre livre) {
        return livreService.modifier(id, livre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        livreService.supprimer(id);
        return ResponseEntity.ok().build();
    }
}