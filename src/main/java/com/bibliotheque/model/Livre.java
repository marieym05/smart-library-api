package com.bibliotheque.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "livres")
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String auteur;

    private String categorie;

    private String description;

    @Column(nullable = false)
    private int quantite;

    @Column(nullable = false)
    private boolean disponible;
}