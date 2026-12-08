package sn.unchk.Demo.Controller;

import sn.unchk.Demo.Entity.Client;
import sn.unchk.Demo.Services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    // POST /api/v1/clients
    public Client createClient(
            @RequestBody @Valid CreateClientDTO clientDTO
    ) {
        return clientService.addClient(clientDTO);
    }

    // /api/v1/clients/3
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
    }
}
