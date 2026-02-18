package com.alura.forohub.infra.security;

import com.alura.forohub.domain.usuarios.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("🔍 Filtro llamado para: " + request.getRequestURI());

        var authHeader = request.getHeader("Authorization");

        if (authHeader != null) {
            System.out.println("🛡️ Token recibido: " + authHeader); // [LOG]
            var token = authHeader.replace("Bearer ", "");

            var nombreUsuario = tokenService.getSubject(token);
            System.out.println("👤 Usuario en el token: " + nombreUsuario); // [LOG]

            if (nombreUsuario != null) {
                var usuario = usuarioRepository.findByLogin(nombreUsuario);
                System.out.println("📂 Usuario encontrado en DB: " + (usuario != null)); // [LOG]

                var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } else {
            System.out.println("⚠️ No hay header Authorization"); // [LOG]
        }
        filterChain.doFilter(request, response);
    }
}
