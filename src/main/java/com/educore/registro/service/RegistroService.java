package com.educore.registro.service;

import com.educore.registro.model.Registro;
import com.educore.registro.repository.RegistroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroService {

    private final RegistroRepository registroRepository;

    public RegistroService(RegistroRepository registroRepository) {
        this.registroRepository = registroRepository;
    }

    public List<Registro> listar() {
        return registroRepository.findAll();
    }

    public Registro buscarPorId(Long id){
        Optional<Registro> registro = registroRepository.findById(id);
        return registro.orElse(null);
    }

    public Registro guardar(Registro registro){
        return registroRepository.save(registro);
    }

    public boolean existePorId(Long id){
        return registroRepository.existsById(id);
    }

    public Registro actualizar(Long id, Registro nuevoRegistro){
        Registro registroExistente = buscarPorId(id);

        if(registroExistente != null){
            registroExistente.setNombreEstudiante(nuevoRegistro.getNombreEstudiante());
            registroExistente.setCurso(nuevoRegistro.getCurso());
            registroExistente.setEstado(nuevoRegistro.getEstado());
            registroExistente.setFechaIngreso(nuevoRegistro.getFechaIngreso());
            registroExistente.setModalidad(nuevoRegistro.getModalidad());

            return registroRepository.save(registroExistente);
        }

        return null;
    }

    public void eliminarPorId(Long id){
        registroRepository.deleteById(id);
    }

    //Método para buscar por el estado del individuo: activo, pendiente y deserto.
    //Utiliza el repository para consultar la base de datos automáticamente
    //y retorna una lista de registros que coincidan con el estado ingresado
    public List<Registro> buscarPorEstado(String estado){
        return registroRepository.findByEstado(estado);
    }
}
