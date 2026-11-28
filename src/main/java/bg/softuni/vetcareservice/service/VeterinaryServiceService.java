package bg.softuni.vetcareservice.service;

import bg.softuni.vetcareservice.entity.VeterinaryService;
import bg.softuni.vetcareservice.exception.ResourceNotFoundException;
import bg.softuni.vetcareservice.repository.VeterinaryServiceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class VeterinaryServiceService {

    private static final Logger logger =
            LoggerFactory.getLogger(VeterinaryServiceService.class);

    private final VeterinaryServiceRepository repository;

    public VeterinaryServiceService(VeterinaryServiceRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public VeterinaryService create(VeterinaryService service) {
        if (repository.existsByNameIgnoreCase(service.getName())) {
            throw new IllegalArgumentException(
                    "Вече съществува услуга с това име."
            );
        }

        VeterinaryService saved = repository.save(service);
        logger.info("Veterinary service created: {}", saved.getName());

        return saved;
    }

    @Transactional(readOnly = true)
    public List<VeterinaryService> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<VeterinaryService> getActiveServices() {
        return repository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public VeterinaryService getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ветеринарната услуга не е намерена."
                ));
    }

    @Transactional
    public VeterinaryService update(UUID id, VeterinaryService updatedService) {
        VeterinaryService existing = getById(id);

        if (!existing.getName().equalsIgnoreCase(updatedService.getName())
                && repository.existsByNameIgnoreCase(updatedService.getName())) {
            throw new IllegalArgumentException(
                    "Вече съществува услуга с това име."
            );
        }

        existing.setName(updatedService.getName());
        existing.setDescription(updatedService.getDescription());
        existing.setPrice(updatedService.getPrice());
        existing.setDurationMinutes(updatedService.getDurationMinutes());
        existing.setActive(updatedService.isActive());

        VeterinaryService saved = repository.save(existing);
        logger.info("Veterinary service updated: {}", saved.getId());

        return saved;
    }

    @Transactional
    public void delete(UUID id) {
        VeterinaryService service = getById(id);
        repository.delete(service);

        logger.info("Veterinary service deleted: {}", id);
    }
}