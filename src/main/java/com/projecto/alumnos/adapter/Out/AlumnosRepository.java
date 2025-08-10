package com.projecto.alumnos.adapter.Out;

import com.projecto.alumnos.domain.model.Alumno;
import com.projecto.alumnos.domain.repository.AlumnoRepo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

public class AlumnosRepository implements AlumnoRepo {

    private final ConcurrentHashMap<String, Alumno> db = new ConcurrentHashMap<>();

    public Mono<Alumno> save(Alumno alumno) {
        db.put(alumno.getId(), alumno);
        return Mono.just(alumno);
    }
    public Flux<Alumno> findbyEstado(Alumno.Estado estado) {
        return Flux.fromStream(db.values().stream().filter(a-> a.getEstado() == estado));
    }
    public Mono<Boolean> existsById(String id) {
        return Mono.just(db.containsKey(id));
    }
}
