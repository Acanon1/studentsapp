package com.projecto.alumnos.adapter.In;


import com.projecto.alumnos.domain.model.Alumno;
import com.projecto.alumnos.port.AlumnoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {
    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @PostMapping
    public Mono<Alumno> registrarAlumno(Alumno alumno) {
        return alumnoService.registrarAlumno(alumno);
    }

    @GetMapping("/activos")
    public Flux<Alumno> activos() {
        return alumnoService.obtenerAlumnos();
    }
}


