package bg.softuni.vetcareservice.controller;

import bg.softuni.vetcareservice.service.VeterinaryServiceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class VeterinaryServiceControllerApiTest {

    @Mock
    private VeterinaryServiceService service;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new VeterinaryServiceController(service))
                .build();
    }

    @Test
    void getAllShouldReturnOk() throws Exception {
        when(service.getAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/services"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(service).getAll();
    }

    @Test
    void getActiveServicesShouldReturnOk() throws Exception {
        when(service.getActiveServices()).thenReturn(List.of());

        mockMvc.perform(get("/api/services/active"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(service).getActiveServices();
    }

    @Test
    void getByIdShouldReturnOk() throws Exception {
        UUID id = UUID.randomUUID();

        when(service.getById(id)).thenReturn(null);

        mockMvc.perform(get("/api/services/{id}", id))
                .andExpect(status().isOk());

        verify(service).getById(id);
    }

    @Test
    void createShouldReturnCreated() throws Exception {
        mockMvc.perform(post("/api/services")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Преглед",
                                    "description": "Общ ветеринарен преглед",
                                    "price": 25.00,
                                    "durationMinutes": 20,
                                    "active": true
                                }
                                """))
                .andExpect(status().isCreated());
    }

    @Test
    void updateShouldReturnOk() throws Exception {
        UUID id = UUID.randomUUID();

        when(service.update(eq(id), any())).thenReturn(null);

        mockMvc.perform(put("/api/services/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Преглед",
                                    "description": "Общ ветеринарен преглед",
                                    "price": 25.00,
                                    "durationMinutes": 20,
                                    "active": true
                                }
                                """))
                .andExpect(status().isOk());

        verify(service).update(eq(id), any());
    }

    @Test
    void deleteShouldReturnNoContent() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/services/{id}", id))
                .andExpect(status().isNoContent());

        verify(service).delete(id);
    }
}