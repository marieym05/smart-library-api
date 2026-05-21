package com.bibliotheque.service;

import com.bibliotheque.model.Emprunt;
import com.bibliotheque.model.Livre;
import com.bibliotheque.repository.EmpruntRepository;
import com.bibliotheque.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EmpruntService {

    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    private LivreRepository livreRepository;

    public List<Emprunt> getTousLesEmprunts() {
        return empruntRepository.findAll();
    }

    public List<Emprunt> getEmpruntsParUtilisateur(Long utilisateurId) {
        return empruntRepository.findByUtilisateurId(utilisateurId);
    }

    // Utilisateur fait une demande d'emprunt
    public Emprunt demanderEmprunt(Emprunt emprunt) {
        emprunt.setLoanDate(LocalDate.now());
        emprunt.setStatus(Emprunt.Statut.EN_ATTENTE);
        return empruntRepository.save(emprunt);
    }

    // Admin confirme la demande
    public Emprunt confirmer(Long id) {
        Emprunt emprunt = empruntRepository.findById(id).orElseThrow();
        emprunt.setStatus(Emprunt.Statut.CONFIRME);
        emprunt.setReturnDate(LocalDate.now().plusDays(14));

        // Diminuer la quantité du livre
        Livre livre = emprunt.getLivre();
        livre.setQuantite(livre.getQuantite() - 1);
        livre.setDisponible(livre.getQuantite() > 0);
        livreRepository.save(livre);

        return empruntRepository.save(emprunt);
    }

    // Admin refuse la demande
    public Emprunt refuser(Long id) {
        Emprunt emprunt = empruntRepository.findById(id).orElseThrow();
        emprunt.setStatus(Emprunt.Statut.REFUSE);
        return empruntRepository.save(emprunt);
    }

    // Admin marque comme retourné
    public Emprunt retourner(Long id) {
        Emprunt emprunt = empruntRepository.findById(id).orElseThrow();
        emprunt.setStatus(Emprunt.Statut.RETOURNE);

        // Augmenter la quantité du livre
        Livre livre = emprunt.getLivre();
        livre.setQuantite(livre.getQuantite() + 1);
        livre.setDisponible(true);
        livreRepository.save(livre);

        return empruntRepository.save(emprunt);
    }

    public void supprimer(Long id) {
        empruntRepository.deleteById(id);
    }
}