package com.educore.registro.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Registro {
    @Id
    //Genera automáticamente un ID único para cada registro para no hacerlo manualmente.
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombreEstudiante;

    @NotBlank
    private String curso;

    @NotBlank
    //Esto entrega error 400, te obliga a poner si o si activo, pendiente o deserto, no acepta otro valor.
    @Pattern(regexp = "activo|pendiente|deserto", message = "Estado inválido solo acepta (activo, pendiente o deserto).")
    private String estado;

    @NotBlank
    private String fechaIngreso;

    @NotBlank
    //Esto entrega error 400, te obliga a poner si o si online o presencial, no acepta otro valor.
    @Pattern(regexp = "online|presencial", message = "Modalidad inválida solo acepta (online o presencial).")
    private String modalidad;

    public Registro() {
    }

    public Registro(Long id, String nombreEstudiante, String curso, String estado, String fechaIngreso, String modalidad) {
        this.id = id;
        this.nombreEstudiante = nombreEstudiante;
        this.curso = curso;
        this.estado = estado;
        this.fechaIngreso = fechaIngreso;
        this.modalidad = modalidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
}
