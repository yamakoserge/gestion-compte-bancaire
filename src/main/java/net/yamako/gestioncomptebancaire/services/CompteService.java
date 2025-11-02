package net.yamako.gestioncomptebancaire.services;

import net.yamako.gestioncomptebancaire.dto.CompteDto;
import net.yamako.gestioncomptebancaire.entities.CompteBancaire;
import net.yamako.gestioncomptebancaire.entities.CompteCourant;
import net.yamako.gestioncomptebancaire.entities.CompteEpargne;

import java.util.List;

public interface CompteService {
    void createAccount(CompteDto compteDto);

    List<CompteEpargne> findComptesEpargne();
    List<CompteCourant> findComptesCourant();
    CompteBancaire findOne(String numCompte);
}
