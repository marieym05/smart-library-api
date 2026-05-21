package com.bibliotheque.controller;

import com.bibliotheque.model.Emprunt;
import com.bibliotheque.service.EmpruntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/emprunts")
@CrossOrigin(origins = "*")
public class EmpruntController {

    @Autowired
    private EmpruntService empruntService;

    @GetMapping
    public List<Emprunt> getTous() {
        return empruntService.getTousLesEmprunts();
    }

    @GetMapping("/utilisateur/{id}")
    public List<Emprunt> getParUtilisateur(@PathVariable Long id) {
        return empruntService.getEmpruntsParUtilisateur(id);
    }

    @PostMapping
    public Emprunt demanderEmprunt(@RequestBody Emprunt emprunt) {
        return empruntService.demanderEmprunt(emprunt);
    }

    @PutMapping("/confirmer/{id}")
    public Emprunt confirmer(@PathVariable Long id) {
        return empruntService.confirmer(id);
    }

    @PutMapping("/refuser/{id}")
    public Emprunt refuser(@PathVariable Long id) {
        return empruntService.refuser(id);
    }

    @PutMapping("/retourner/{id}")
    public Emprunt retourner(@PathVariable Long id) {
        return empruntService.retourner(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        empruntService.supprimer(id);
        return ResponseEntity.ok().build();
    }
}