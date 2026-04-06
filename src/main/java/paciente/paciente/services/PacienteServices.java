package paciente.paciente.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import paciente.paciente.model.Paciente;
import paciente.paciente.repositorio.PacienteRepositorio;
import java.util.List;

@Service
public class PacienteServices {

    @Autowired
    private PacienteRepositorio repository;

    public void registrar(Paciente p) {
        repository.guardar(p);
    }

    public List<Paciente> listar() {
        return repository.buscarTodos();
    }
}