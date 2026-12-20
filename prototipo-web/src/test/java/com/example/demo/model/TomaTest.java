
package com.example.demo.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class TomaTest {

    @Test
    @DisplayName("Comprobar el constructor vacío")
    void constructor_SinDatos_DevuelveNulos() {

        // Arrange y Act
        Toma toma = new Toma();

        // Assert
        assertNull(toma.getId());
        assertNull(toma.getMedicamento());
        assertNull(toma.getHoraProgramada());
        assertNull(toma.getEstado());
    }

    @Test
    @DisplayName("Comprobar el identificador de la toma")
    void setId_ValorValido_DevuelveId() {

        // Arrange
        Toma toma = new Toma();

        // Act
        toma.setId(1L);

        // Assert
        assertEquals(1L, toma.getId());
    }

    @Test
    @DisplayName("Comprobar el nombre del medicamento")
    void setMedicamento_ValorValido_DevuelveMedicamento() {

        // Arrange
        Toma toma = new Toma();

        // Act
        toma.setMedicamento("Paracetamol");

        // Assert
        assertEquals("Paracetamol", toma.getMedicamento());
    }

    @Test
    @DisplayName("Comprobar la hora programada")
    void setHoraProgramada_ValorValido_DevuelveHora() {

        // Arrange
        Toma toma = new Toma();

        // Act
        toma.setHoraProgramada("08:00");

        // Assert
        assertEquals("08:00", toma.getHoraProgramada());
    }

    @Test
    @DisplayName("Comprobar el estado de la toma")
    void setEstado_ValorValido_DevuelveEstado() {

        // Arrange
        Toma toma = new Toma();

        // Act
        toma.setEstado("Pendiente");

        // Assert
        assertEquals("Pendiente", toma.getEstado());
    }

    @Test
    @DisplayName("Modificar los datos de una toma")
    void setters_DatosExistentes_ModificaValores() {

        // Arrange
        Toma toma = new Toma();
        toma.setMedicamento("Paracetamol");
        toma.setHoraProgramada("08:00");
        toma.setEstado("Pendiente");

        // Act
        toma.setMedicamento("Ibuprofeno");
        toma.setHoraProgramada("12:00");
        toma.setEstado("Realizada");

        // Assert
        assertEquals("Ibuprofeno", toma.getMedicamento());
        assertEquals("12:00", toma.getHoraProgramada());
        assertEquals("Realizada", toma.getEstado());
    }

    @Test
    @DisplayName("Asignar valores nulos a una toma")
    void setters_ValoresNulos_DevuelveNulos() {

        // Arrange
        Toma toma = new Toma();
        toma.setId(1L);
        toma.setMedicamento("Paracetamol");
        toma.setHoraProgramada("08:00");
        toma.setEstado("Pendiente");

        // Act
        toma.setId(null);
        toma.setMedicamento(null);
        toma.setHoraProgramada(null);
        toma.setEstado(null);

        // Assert
        assertNull(toma.getId());
        assertNull(toma.getMedicamento());
        assertNull(toma.getHoraProgramada());
        assertNull(toma.getEstado());
    }
}
