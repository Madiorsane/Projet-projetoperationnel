package sn.unchk.Demo.Services;

import sn.unchk.Demo.DTO.CreateClientDTO;
import sn.unchk.Demo.Entity.Client;
import sn.unchk.Demo.Repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client addClient(CreateClientDTO clientDTO) {
        return clientRepository.save(client);
    }

    public List<Client> listClients() {
        return clientRepository.findAll();
    }
}