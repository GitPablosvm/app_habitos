package com.habitos.app_habitos.dto;

import java.util.UUID;

public class UsuarioDto {
    
    private UUID id;
    private String nombre;
    private String correo;

    //Constructiores getters y setters
    
    public UsuarioDto() {}

    public UsuarioDto(UUID id, String nombre, String correo) {
        this.id = id; this.nombre = nombre; this.correo = correo;
    }

    public UUID getId() {
        return id; }

    public void setId(UUID id) {
        this.id = id; }

    public String getNombre() {
        return nombre; }

    public void setNombre(String nombre) {
        this.nombre = nombre; }

    public String getCorreo() {
        return correo; }

    public void setCorreo(String correo) {
        this.correo = correo; }
}
