package net.yamako.gestioncomptebancaire.services;

import net.yamako.gestioncomptebancaire.dto.ClientDto;
import net.yamako.gestioncomptebancaire.entities.Client;
import net.yamako.gestioncomptebancaire.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService{
    private final ClientRepository clientRepository;
    ClientServiceImpl(final ClientRepository clientRepository){
this.clientRepository = clientRepository;
    }
    @Override
    public void createNewClient(ClientDto clientDto) {
    Client client = new Client();
    client.setNom(clientDto.getNom());
    client.setBirthday(clientDto.getBirthday());
    client.setEmail(clientDto.getEmail());
    client.setPrenom(clientDto.getPrenom());
    client.setTelephone(clientDto.getTelephone());

    this.clientRepository.save(client);
    }

    @Override
    public List<Client> findAll() {
        return this.clientRepository.findAll();
    }

    @Override
    public Client findOne(long id) {
        return this.clientRepository.getReferenceById(id);
    }
}
