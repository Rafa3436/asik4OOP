package asikOOP.transport.management.system.controller;

import asikOOP.transport.management.system.TransportRequest;
import asikOOP.transport.management.system.Transport;
import asikOOP.transport.management.system.TransportRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transports")
public class TransportPutController {

    private final TransportRepo repo;

    public TransportPutController(TransportRepo repo) {
        this.repo = repo;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transport> update(@PathVariable long id, @RequestBody TransportRequest req) {
        if (req.getModel() == null || req.getModel().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        boolean ok = repo.update(id, req.isBusTaxi(), req.getModel());
        if (!ok) return ResponseEntity.notFound().build();

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
