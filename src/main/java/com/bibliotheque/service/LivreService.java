package com.bibliotheque.service;

import com.bibliotheque.model.Livre;
import com.bibliotheque.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    @Autowired
    private LivreRepository livreRepository;

    public List<Livre> getTousLesLivres() {
        return livreRepository.findAll();
    }

    public List<Livre> getLivresDisponibles() {
        return livreRepository.findByDisponibleTrue();
    }

    public List<Livre> rechercherParTitre(String titre) {
        return livreRepository.findByTitreContainingIgnoreCase(titre);
    }

    public List<Livre> rechercherParAuteur(String auteur) {
        return livreRepository.findByAuteurContainingIgnoreCase(auteur);
    }

    public List<Livre> rechercherParCategorie(String categorie) {
        return livreRepository.findByCategorieIgnoreCase(categorie);
    }

    public Optional<Livre> getLivreParId(Long id) {
        return livreRepository.findById(id);
    }

    public Livre ajouter(Livre livre) {
        livre.setDisponible(livre.getQuantite() > 0);
        return livreRepository.save(livre);
    }

    public Livre modifier(Long id, Livre nouveau) {
        nouveau.setId(id);
        nouveau.setDisponible(nouveau.getQuantite() > 0);
        return livreRepository.save(nouveau);
    }

    public void supprimer(Long id) {
        livreRepository.deleteById(id);
    }
}