package net.yamako.gestioncomptebancaire.repository;

import net.yamako.gestioncomptebancaire.entities.CompteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository @Transactional
public interface CompteBancaireRepository extends JpaRepository<CompteBancaire, Long> {
Optional<CompteBancaire> findByNumCompte(@Param("numCompte")String numCompte);
}
