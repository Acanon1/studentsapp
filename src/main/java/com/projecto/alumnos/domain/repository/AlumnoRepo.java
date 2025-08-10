package com.projecto.alumnos.domain.repository;

import com.projecto.alumnos.domain.model.Alumno;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoRepo {

    Mono<Alumno> save(Alumno alumno);
    Flux<Alumno> findbyEstado(Alumno.Estado estado);
    Mono<Boolean> existsById(String id);


}
