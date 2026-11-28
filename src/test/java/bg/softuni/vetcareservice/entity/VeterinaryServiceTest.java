package bg.softuni.vetcareservice.entity;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VeterinaryServiceTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        validatorFactory.close();
    }

    @Test
    void constructorShouldSetActiveToTrue() {
        VeterinaryService service = new VeterinaryService();

        assertTrue(service.isActive());
    }

    @Test
    void gettersAndSettersShouldWorkCorrectly() {
        VeterinaryService service = new VeterinaryService();

        UUID id = UUID.randomUUID();

        service.setId(id);
        service.setName("Преглед");
        service.setDescription("Общ ветеринарен преглед");
        service.setPrice(new BigDecimal("25.00"));
        service.setDurationMinutes(30);
        service.setActive(false);

        assertEquals(id, service.getId());
        assertEquals("Преглед", service.getName());
        assertEquals("Общ ветеринарен преглед", service.getDescription());
        assertEquals(new BigDecimal("25.00"), service.getPrice());
        assertEquals(30, service.getDurationMinutes());
        assertFalse(service.isActive());
    }

    @Test
    void validServiceShouldHaveNoValidationErrors() {
        VeterinaryService service = createValidService();

        assertTrue(validator.validate(service).isEmpty());
    }

    @Test
    void blankNameShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setName(" ");

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void nameLongerThan100CharactersShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setName("A".repeat(101));

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void negativePriceShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setPrice(new BigDecimal("-1.00"));

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void nullPriceShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setPrice(null);

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void zeroDurationShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setDurationMinutes(0);

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void nullDurationShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setDurationMinutes(null);

        assertFalse(validator.validate(service).isEmpty());
    }

    @Test
    void descriptionLongerThan1000CharactersShouldFailValidation() {
        VeterinaryService service = createValidService();
        service.setDescription("A".repeat(1001));

        assertFalse(validator.validate(service).isEmpty());
    }

    private VeterinaryService createValidService() {
        VeterinaryService service = new VeterinaryService();
        service.setName("Преглед");
        service.setDescription("Общ ветеринарен преглед");
        service.setPrice(new BigDecimal("25.00"));
        service.setDurationMinutes(30);
        service.setActive(true);

        return service;
    }
}