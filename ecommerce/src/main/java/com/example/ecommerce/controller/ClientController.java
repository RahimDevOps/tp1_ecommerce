
package com.example.ecommerce.controller;

import com.example.ecommerce.model.Client;
import com.example.ecommerce.service.ClientService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // POST - Add Client
    @PostMapping("/add")
    public ResponseEntity<Client> addClient(
            @RequestBody Client client) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientService.addClient(client));
    }

    // GET - Get All Clients
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    // GET - Get Client By ID
    @GetMapping("/get/{id}")
    public ResponseEntity<Client> getClientById(
            @PathVariable String id) {

        return clientService.getClientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT - Update Client
    @PutMapping("/update/{id}")
    public ResponseEntity<Client> updateClient(
            @PathVariable String id,
            @RequestBody Client client) {

        return clientService.updateClient(id, client)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - Delete Client
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteClient(
            @PathVariable String id) {

        if (clientService.deleteClient(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
