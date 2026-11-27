package bg.softuni.vetcareservice.repository;

import bg.softuni.vetcareservice.entity.VeterinaryService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VeterinaryServiceRepository extends JpaRepository<VeterinaryService, UUID> {

    List<VeterinaryService> findByActiveTrue();

    boolean existsByNameIgnoreCase(String name);
}