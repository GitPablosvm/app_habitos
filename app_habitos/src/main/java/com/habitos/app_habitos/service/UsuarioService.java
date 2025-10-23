package com.habitos.app_habitos.service;

import com.habitos.app_habitos.dto.RegistroDto;
import com.habitos.app_habitos.dto.UsuarioDto;
import com.habitos.app_habitos.model.Usuario;
import com.habitos.app_habitos.dto.LoginDto;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioService {

    UsuarioDto registar(RegistroDto dto);

    Optional<Usuario> buscarPorId(UUID id);
    Optional<Usuario> buscarPorCorreo(String correo);
    boolean validarCredenciales(loginDto dto);
    
}
