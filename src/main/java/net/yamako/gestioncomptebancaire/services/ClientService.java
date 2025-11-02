package net.yamako.gestioncomptebancaire.services;

import net.yamako.gestioncomptebancaire.dto.ClientDto;
import net.yamako.gestioncomptebancaire.entities.Client;

import java.util.List;

public interface ClientService {
    void createNewClient(ClientDto clientDto);

    List<Client> findAll();

    Client findOne(long id);
}
