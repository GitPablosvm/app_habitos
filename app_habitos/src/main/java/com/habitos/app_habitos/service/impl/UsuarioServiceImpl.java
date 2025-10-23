package com.habitos.app_habitos.service.impl;

import com.habitos.app_habitos.dto.LoginDto;
import com.habitos.app_habitos.dto.RegistroDto;
import com.habitos.app_habitos.dto.UsuarioDto;
import com.habitos.app_habitos.model.Usuario;
import com.habitos.app_habitos.repository.UsuarioRepository;
import com.habitos.app_habitos.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UsuarioDto registrar (RegistroDto dto) {
        final String correoNormalizado = dto.getCorreo().trim().toLowerCase();

        if (usuarioRepository.existsByCorreo(correoNormalizado)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre().trim());
        usuario.setCorreo(correoNormalizado);
        usuario.setContrasena(passwordEncoder.encode(dto.getContrasena()));

        Usuario guardado = usuarioRepository.save(usuario);

        return new UsuarioDto(guardado.getId(), guardado.getNombre(), guardado.getCorreo());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(UUID id) {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo.trim().toLowerCase());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean validarCredenciales(LoginDto dto) {
        String correo = dto.getCorreo().trim().toLowerCase();
        return usuarioRepository.findByCorreo(correo)
                .map(u -> passwordEncoder.matches(dto.getContrasena(), u.getContrasena()))
                .orElse(false);
    }
}
