package net.yamako.gestioncomptebancaire.services;

import net.yamako.gestioncomptebancaire.dto.CompteDto;
import net.yamako.gestioncomptebancaire.entities.CompteBancaire;
import net.yamako.gestioncomptebancaire.entities.CompteCourant;
import net.yamako.gestioncomptebancaire.entities.CompteEpargne;
import net.yamako.gestioncomptebancaire.repository.ClientRepository;
import net.yamako.gestioncomptebancaire.repository.CompteBancaireRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompteServiceImpl implements CompteService{
private final  CompteBancaireRepository compteBancaireRepository;
private final ClientRepository clientRepository;
    CompteServiceImpl(
            final CompteBancaireRepository compteBancaireRepository,
            final ClientRepository clientRepository


                      ){
        this.clientRepository = clientRepository;
        this.compteBancaireRepository = compteBancaireRepository;
    }
    @Override
    public void createAccount(CompteDto compteDto) {

    }

    @Override
    public List<CompteEpargne> findComptesEpargne() {
        return null;
    }

    @Override
    public List<CompteCourant> findComptesCourant() {
        return null;
    }

    @Override
    public CompteBancaire findOne(String numCompte) {
        return null;
    }
}
