package com.habitos.app_habitos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistroDto {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "Correo inválido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    private String contrasena;

    //Getters y Setters
    
    public String getNombre() {
        return nombre; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() {
        return correo; }
    
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() {
        return contrasena; }
    
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}