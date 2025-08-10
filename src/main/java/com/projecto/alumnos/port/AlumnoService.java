package com.projecto.alumnos.port;

import com.projecto.alumnos.domain.model.Alumno;
import com.projecto.alumnos.domain.repository.AlumnoRepo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class AlumnoService {

    private final AlumnoRepo alumnoRepo;

    public AlumnoService(AlumnoRepo alumnoRepo) {
        this.alumnoRepo = alumnoRepo;
    }

    public Mono<Alumno> registrarAlumno(Alumno alumno) {
        return alumnoRepo.existsById(alumno.getId())
                .flatMap(exists -> exists
                        ? Mono.error(new IllegalArgumentException("ID already exists"))
                        : alumnoRepo.save(alumno));
    }

    public Flux<Alumno> obtenerAlumnos() {
        return alumnoRepo.findbyEstado(Alumno.Estado.ACTIVO);
    }


}
