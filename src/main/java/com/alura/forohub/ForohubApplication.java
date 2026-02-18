package com.alura.forohub;

import com.alura.forohub.domain.usuarios.Usuario;
import com.alura.forohub.domain.usuarios.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder; // Importante

@SpringBootApplication
public class ForohubApplication {

    public static void main(String[] args) {
        SpringApplication.run(ForohubApplication.class, args);
    }

    @Bean
    public CommandLineRunner generarUsuario(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (repository.findByLogin("admin@email.com") == null) {

                Usuario nuevoUsuario = new Usuario(
                        null,
                        "admin@email.com",
                        passwordEncoder.encode("123456")
                );

                repository.save(nuevoUsuario);
                System.out.println("✅ USUARIO CREADO: admin@email.com / 123456");
            } else {
                System.out.println("ℹ️ El usuario ya existe");
            }
        };
    }
}
