package com.bibliotheque.repository;

import com.bibliotheque.model.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    List<Emprunt> findByUtilisateurId(Long utilisateurId);
    List<Emprunt> findByLivreId(Long livreId);
    List<Emprunt> findByStatus(Emprunt.Statut status);
}