package bg.softuni.vetcareservice.controller;

import bg.softuni.vetcareservice.entity.VeterinaryService;
import bg.softuni.vetcareservice.service.VeterinaryServiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/services")
public class VeterinaryServiceController {

    private final VeterinaryServiceService service;

    public VeterinaryServiceController(VeterinaryServiceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VeterinaryService> create(
            @Valid @RequestBody VeterinaryService veterinaryService) {

        VeterinaryService created = service.create(veterinaryService);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<VeterinaryService>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<VeterinaryService>> getActiveServices() {
        return ResponseEntity.ok(service.getActiveServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeterinaryService> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeterinaryService> update(
            @PathVariable UUID id,
            @Valid @RequestBody VeterinaryService updatedService) {

        return ResponseEntity.ok(service.update(id, updatedService));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}