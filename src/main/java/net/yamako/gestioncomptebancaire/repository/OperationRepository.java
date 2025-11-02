package net.yamako.gestioncomptebancaire.repository;

import net.yamako.gestioncomptebancaire.entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository @Transactional
public interface OperationRepository extends JpaRepository<Operation, Long> {
}
