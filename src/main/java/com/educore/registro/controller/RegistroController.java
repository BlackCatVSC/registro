package com.educore.registro.controller;
import com.educore.registro.model.Registro;
import com.educore.registro.service.RegistroService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registros")
public class RegistroController {
    private final RegistroService registroService;

    public RegistroController(RegistroService registroService){
        this.registroService = registroService;
    }

    @GetMapping
    public List<Registro> listar(){
        return registroService.listar();
    }

    @GetMapping("/{id}")
    public Registro buscarPorId(@PathVariable Long id){
        return registroService.buscarPorId(id);
    }

    @PostMapping
    public Registro guardar(@Valid @RequestBody Registro registro){
        return registroService.guardar(registro);
    }

    @PutMapping("/{id}")
    public Registro actualizar(@PathVariable Long id, @Valid @RequestBody Registro registro){
        return registroService.actualizar(id, registro);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        registroService.eliminarPorId(id);
    }

    //Este metodo permite buscar por el "estado" del individuo: activo, pendiente y deserto.
    @GetMapping("/estado/{estado}")
    public List<Registro> listarPorEstado(@PathVariable String estado){
        return registroService.buscarPorEstado(estado);
    }
}
