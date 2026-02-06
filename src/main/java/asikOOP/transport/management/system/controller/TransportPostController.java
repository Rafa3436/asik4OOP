package asikOOP.transport.management.system.controller;

import asikOOP.transport.management.system.TransportRequest;
import asikOOP.transport.management.system.Transport;
import asikOOP.transport.management.system.TransportRepo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transports")
public class TransportPostController {

    private final TransportRepo repo;

    public TransportPostController(TransportRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transport create(@RequestBody TransportRequest req) {
        if (req.getModel() == null || req.getModel().isBlank()) {
            throw new IllegalArgumentException("model must not be empty");
        }
        return repo.insert(req.isBusTaxi(), req.getModel());
    }
}
