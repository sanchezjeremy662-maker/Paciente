package paciente.paciente.repositorio;

import org.springframework.stereotype.Repository;
import paciente.paciente.model.Paciente;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PacienteRepositorio {

    private List<Paciente> listaPacientes = new ArrayList<>();

    public void guardar(Paciente p) {
        listaPacientes.add(p);
    }

    public List<Paciente> buscarTodos() {
        return listaPacientes;
    }
}