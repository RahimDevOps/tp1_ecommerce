
package com.example.ecommerce.service;

import com.example.ecommerce.model.Client;
import com.example.ecommerce.repository.ClientRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // Add Client
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    // Get All Clients
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Get Client By ID
    public Optional<Client> getClientById(String id) {
        return clientRepository.findById(id);
    }

    // Update Client
    public Optional<Client> updateClient(String id, Client newClient) {
        return clientRepository.findById(id).map(client -> {

            client.setName(newClient.getName());
            client.setEmail(newClient.getEmail());
            client.setPhone(newClient.getPhone());
            client.setAddress(newClient.getAddress());

            return clientRepository.save(client);
        });
    }

    // Delete Client
    public boolean deleteClient(String id) {

        if (!clientRepository.existsById(id)) {
            return false;
        }

        clientRepository.deleteById(id);
        return true;
    }
}
