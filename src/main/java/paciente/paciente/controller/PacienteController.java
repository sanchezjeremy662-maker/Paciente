package paciente.paciente.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import paciente.paciente.model.Paciente;
import paciente.paciente.services.PacienteServices;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteServices service;

    @PostMapping
    public String crear(@RequestBody Paciente p) {
        service.registrar(p);
        return "Paciente registrado con éxito!";
    }

    @GetMapping
    public List<Paciente> verTodos() {
        return service.listar();
    }
}