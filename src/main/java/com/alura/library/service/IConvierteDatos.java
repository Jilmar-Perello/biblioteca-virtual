package com.alura.library.service;

public interface IConvierteDatos {
    <T> T obtenerDatos(String json, Class<T> clase);
}
