package com.habitos.app_habitos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginDto {

    @Email(message = "Correo inválido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    private String contrasena;

    //Getters y Setters
    public String getCorreo() {
        return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() {
        return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}