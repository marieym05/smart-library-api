package com.bibliotheque.service;

import com.bibliotheque.model.Utilisateur;
import com.bibliotheque.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public List<Utilisateur> getTousLesUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    public Optional<Utilisateur> getUtilisateurParId(Long id) {
        return utilisateurRepository.findById(id);
    }

    public Utilisateur inscrire(Utilisateur utilisateur) {
        utilisateur.setRole(Utilisateur.Role.CLIENT);
        return utilisateurRepository.save(utilisateur);
    }

    public Optional<Utilisateur> connecter(String email, String motDePasse) {
        return utilisateurRepository.findByEmailAndMotDePasse(email, motDePasse);
    }

    public Utilisateur modifier(Long id, Utilisateur nouveau) {
        nouveau.setId(id);
        return utilisateurRepository.save(nouveau);
    }

    public void supprimer(Long id) {
        utilisateurRepository.deleteById(id);
    }
}