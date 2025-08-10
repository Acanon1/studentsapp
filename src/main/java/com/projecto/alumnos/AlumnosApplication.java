package com.projecto.alumnos;

import com.projecto.alumnos.adapter.Out.AlumnosRepository;
import com.projecto.alumnos.port.AlumnoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AlumnosApplication {

	public static void main(String[] args) {
		SpringApplication.run(AlumnosApplication.class, args);
	}

	@Bean
	public AlumnosRepository alumnoRepository() {
		return new AlumnosRepository();
	}

	@Bean
	public AlumnoService alumnoService(AlumnosRepository repo) {
		return new AlumnoService(repo);
	}


}
