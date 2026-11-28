package bg.softuni.vetcareservice;

import bg.softuni.vetcareservice.entity.VeterinaryService;
import bg.softuni.vetcareservice.exception.ResourceNotFoundException;
import bg.softuni.vetcareservice.repository.VeterinaryServiceRepository;
import bg.softuni.vetcareservice.service.VeterinaryServiceService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VeterinaryServiceServiceTest {

    @Mock
    private VeterinaryServiceRepository repository;

    @InjectMocks
    private VeterinaryServiceService service;

    @Test
    void createShouldSaveService() {
        VeterinaryService veterinaryService = createService("Преглед");

        when(repository.existsByNameIgnoreCase("Преглед")).thenReturn(false);
        when(repository.save(veterinaryService)).thenReturn(veterinaryService);

        VeterinaryService result = service.create(veterinaryService);

        assertSame(veterinaryService, result);
        verify(repository).save(veterinaryService);
    }

    @Test
    void createShouldThrowExceptionWhenNameAlreadyExists() {
        VeterinaryService veterinaryService = createService("Преглед");

        when(repository.existsByNameIgnoreCase("Преглед")).thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.create(veterinaryService)
        );

        verify(repository, never()).save(any());
    }

    @Test
    void getAllShouldReturnAllServices() {
        List<VeterinaryService> services = List.of(
                createService("Преглед"),
                createService("Ваксинация")
        );

        when(repository.findAll()).thenReturn(services);

        List<VeterinaryService> result = service.getAll();

        assertEquals(2, result.size());
        assertSame(services, result);
    }

    @Test
    void getActiveServicesShouldReturnActiveServices() {
        List<VeterinaryService> services = List.of(
                createService("Преглед")
        );

        when(repository.findByActiveTrue()).thenReturn(services);

        List<VeterinaryService> result = service.getActiveServices();

        assertEquals(1, result.size());
        assertSame(services, result);
        verify(repository).findByActiveTrue();
    }

    @Test
    void getByIdShouldReturnServiceWhenFound() {
        UUID id = UUID.randomUUID();
        VeterinaryService veterinaryService = createService("Преглед");

        when(repository.findById(id)).thenReturn(Optional.of(veterinaryService));

        VeterinaryService result = service.getById(id);

        assertSame(veterinaryService, result);
    }

    @Test
    void getByIdShouldThrowExceptionWhenNotFound() {
        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.getById(id)
        );
    }

    @Test
    void updateShouldUpdateExistingService() {
        UUID id = UUID.randomUUID();

        VeterinaryService existing = createService("Преглед");
        VeterinaryService updated = createService("Нов преглед");

        updated.setDescription("Ново описание");
        updated.setPrice(new BigDecimal("50.00"));
        updated.setDurationMinutes(30);
        updated.setActive(false);

        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        VeterinaryService result = service.update(id, updated);

        assertSame(existing, result);
        assertEquals("Нов преглед", result.getName());
        assertEquals("Ново описание", result.getDescription());
        assertEquals(new BigDecimal("50.00"), result.getPrice());
        assertEquals(30, result.getDurationMinutes());
        assertFalse(result.isActive());

        verify(repository).save(existing);
    }

    @Test
    void updateShouldThrowExceptionWhenAnotherServiceHasSameName() {
        UUID id = UUID.randomUUID();

        VeterinaryService existing = createService("Преглед");
        VeterinaryService updated = createService("Ваксинация");

        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.existsByNameIgnoreCase("Ваксинация")).thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.update(id, updated)
        );

        verify(repository, never()).save(any());
    }

    @Test
    void deleteShouldDeleteExistingService() {
        UUID id = UUID.randomUUID();
        VeterinaryService veterinaryService = createService("Преглед");

        when(repository.findById(id)).thenReturn(Optional.of(veterinaryService));

        service.delete(id);

        verify(repository).delete(veterinaryService);
    }

    @Test
    void deleteShouldThrowExceptionWhenServiceNotFound() {
        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.delete(id)
        );

        verify(repository, never()).delete(any());
    }

    private VeterinaryService createService(String name) {
        VeterinaryService veterinaryService = new VeterinaryService();
        veterinaryService.setName(name);
        veterinaryService.setDescription("Описание");
        veterinaryService.setPrice(new BigDecimal("25.00"));
        veterinaryService.setDurationMinutes(20);
        veterinaryService.setActive(true);

        return veterinaryService;
    }
}