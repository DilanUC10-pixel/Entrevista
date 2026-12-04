package com.example.taskmanager.service;

import com.example.taskmanager.dto.LoginRequest;
import com.example.taskmanager.dto.LoginResponse;
import com.example.taskmanager.model.UsuarioModel;
import com.example.taskmanager.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioModel guardar(UsuarioModel usuario) {
        validar(usuario);
        if (usuario.getContrasena() == null || usuario.getContrasena().length() < 8) {
            throw error(HttpStatus.BAD_REQUEST, "La contraseña debe tener al menos 8 caracteres");
        }
        if (repository.existsByCorreo(usuario.getCorreo())) {
            throw error(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        // valores que el cliente no debe decidir
        usuario.setIdUsuario(null);
        usuario.setRol(0);
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        return repository.save(usuario);
    }

    public LoginResponse iniciarSesion(LoginRequest request) {
        UsuarioModel usuario = repository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> error(HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
            throw error(HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos");
        }

        return new LoginResponse(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol()
        );
    }

    public UsuarioModel buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public List<UsuarioModel> listar() {
        return repository.findAll();
    }

    public UsuarioModel actualizar(Integer id, UsuarioModel request) {
        validar(request);
        UsuarioModel usuario = buscarPorId(id);

        if (!request.getCorreo().equals(usuario.getCorreo())
                && repository.existsByCorreo(request.getCorreo())) {
            throw error(HttpStatus.CONFLICT, "El correo ya está registrado");
        }

        usuario.setNombre(request.getNombre());
        usuario.setApellidoPaterno(request.getApellidoPaterno());
        usuario.setApellidoMaterno(request.getApellidoMaterno());
        usuario.setTelefono(request.getTelefono());
        usuario.setCorreo(request.getCorreo());
        usuario.setDireccion(request.getDireccion());
        return repository.save(usuario);
    }

    public void eliminar(Integer id) {
        repository.delete(buscarPorId(id));
    }

    private void validar(UsuarioModel usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw error(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (usuario.getCorreo() == null || !usuario.getCorreo().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw error(HttpStatus.BAD_REQUEST, "El correo no es válido");
        }
    }

    private ResponseStatusException error(HttpStatus status, String mensaje) {
        return new ResponseStatusException(status, mensaje);
    }
}