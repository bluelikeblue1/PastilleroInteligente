package com.example.demo.service;

import com.example.demo.model.Toma;
import com.example.demo.model.TomaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests unitarios de TomaService")
class TomaServiceTest {

    @Mock
    private TomaRepository tomaRepository;

    @InjectMocks
    private TomaService tomaService;

    // ---------- obtenerTodas ----------

    @Test
    @DisplayName("Obtener todas las tomas cuando existen datos devuelve la lista completa")
    void obtenerTodas_hayTomas_devuelveLista() {
        // Arrange
        Toma t1 = crearToma(1L, "Paracetamol", "08:00", "PENDIENTE");
        Toma t2 = crearToma(2L, "Ibuprofeno", "14:00", "TOMADA");
        when(tomaRepository.findAll()).thenReturn(List.of(t1, t2));

        // Act
        List<Toma> resultado = tomaService.obtenerTodas();

        // Assert
        assertEquals(2, resultado.size());
        assertEquals("Paracetamol", resultado.get(0).getMedicamento());
        verify(tomaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Obtener todas las tomas cuando no hay datos devuelve una lista vacía")
    void obtenerTodas_sinTomas_devuelveListaVacia() {
        // Arrange
        when(tomaRepository.findAll()).thenReturn(List.of());

        // Act
        List<Toma> resultado = tomaService.obtenerTodas();

        // Assert
        assertTrue(resultado.isEmpty());
        verify(tomaRepository, times(1)).findAll();
    }

    // ---------- obtenerPorId ----------

    @Test
    @DisplayName("Obtener una toma por id existente devuelve la toma")
    void obtenerPorId_idExistente_devuelveToma() {
        // Arrange
        Toma toma = crearToma(1L, "Paracetamol", "08:00", "PENDIENTE");
        when(tomaRepository.findById(1L)).thenReturn(Optional.of(toma));

        // Act
        Optional<Toma> resultado = tomaService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Paracetamol", resultado.get().getMedicamento());
        verify(tomaRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Obtener una toma por id inexistente devuelve Optional vacío")
    void obtenerPorId_idInexistente_devuelveVacio() {
        // Arrange
        when(tomaRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Toma> resultado = tomaService.obtenerPorId(99L);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(tomaRepository, times(1)).findById(99L);
    }

    // ---------- crear ----------

    @Test
    @DisplayName("Crear una toma fuerza el id a null y la guarda en el repositorio")
    void crear_tomaConId_fuerzaIdNullYGuarda() {
        // Arrange
        Toma entrada = crearToma(10L, "Ibuprofeno 600mg", "08:00", "PENDIENTE");
        Toma guardada = crearToma(1L, "Ibuprofeno 600mg", "08:00", "PENDIENTE");
        when(tomaRepository.save(entrada)).thenReturn(guardada);

        // Act
        Toma resultado = tomaService.crear(entrada);

        // Assert
        assertNull(entrada.getId()); // verifica que crear() puso el id a null
        assertEquals(1L, resultado.getId());
        assertEquals("Ibuprofeno 600mg", resultado.getMedicamento());
        verify(tomaRepository, times(1)).save(entrada);
    }

    // ---------- actualizar ----------

    @Test
    @DisplayName("Actualizar una toma existente modifica sus datos y la guarda")
    void actualizar_idExistente_actualizaYDevuelveToma() {
        // Arrange
        Toma existente = crearToma(1L, "Paracetamol", "08:00", "PENDIENTE");
        Toma nuevosDatos = crearToma(null, "Ibuprofeno", "12:00", "TOMADA");

        when(tomaRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(tomaRepository.save(existente)).thenReturn(existente);

        // Act
        Optional<Toma> resultado = tomaService.actualizar(1L, nuevosDatos);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Ibuprofeno", resultado.get().getMedicamento());
        assertEquals("12:00", resultado.get().getHoraProgramada());
        assertEquals("TOMADA", resultado.get().getEstado());
        verify(tomaRepository, times(1)).findById(1L);
        verify(tomaRepository, times(1)).save(existente);
    }

    @Test
    @DisplayName("Actualizar una toma inexistente devuelve Optional vacío y no guarda")
    void actualizar_idInexistente_devuelveVacioYNoGuarda() {
        // Arrange
        Toma nuevosDatos = crearToma(null, "Ibuprofeno", "12:00", "TOMADA");
        when(tomaRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Toma> resultado = tomaService.actualizar(99L, nuevosDatos);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(tomaRepository, times(1)).findById(99L);
        verify(tomaRepository, never()).save(any());
    }

    // ---------- borrar ----------

    @Test
    @DisplayName("Borrar una toma existente la elimina y devuelve true")
    void borrar_idExistente_eliminaYDevuelveTrue() {
        // Arrange
        when(tomaRepository.existsById(1L)).thenReturn(true);

        // Act
        boolean resultado = tomaService.borrar(1L);

        // Assert
        assertTrue(resultado);
        verify(tomaRepository, times(1)).existsById(1L);
        verify(tomaRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Borrar una toma inexistente no elimina nada y devuelve false")
    void borrar_idInexistente_noEliminaYDevuelveFalse() {
        // Arrange
        when(tomaRepository.existsById(99L)).thenReturn(false);

        // Act
        boolean resultado = tomaService.borrar(99L);

        // Assert
        assertFalse(resultado);
        verify(tomaRepository, times(1)).existsById(99L);
        verify(tomaRepository, never()).deleteById(any());
    }

    // Método auxiliar para no repetir código al preparar datos (Arrange)
    private Toma crearToma(Long id, String medicamento, String hora, String estado) {
        Toma toma = new Toma();
        toma.setId(id);
        toma.setMedicamento(medicamento);
        toma.setHoraProgramada(hora);
        toma.setEstado(estado);
        return toma;
    }
}