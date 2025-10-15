package model;

/**
 * Clase abstracta que representa un material en la biblioteca.
 * Implementa el principio de Herencia y define el contrato base para todos los materiales.
 * 
 * @author Equipo Biblioteca
 * @version 1.0
 */
public abstract class Material {
    
    // Atributos protegidos para ser accesibles por las subclases
    protected String codigo;
    protected String titulo;
    protected String autor;
    protected boolean disponible;
    
    /**
     * Constructor de Material
     * @param codigo Código único del material
     * @param titulo Título del material
     * @param autor Autor del material
     */
    public Material(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true; // Por defecto está disponible
    }
    
    /**
     * Método abstracto que debe ser implementado por las subclases.
     * Implementa el principio de Polimorfismo.
     * @return Tipo específico del material
     */
    public abstract String getTipo();
    
    /**
     * Verifica si el material está disponible para préstamo
     * @return true si está disponible, false en caso contrario
     */
    public boolean estaDisponible() {
        return disponible;
    }
    
    /**
     * Marca el material como no disponible
     */
    public void marcarComoNoDisponible() {
        this.disponible = false;
    }
    
    /**
     * Marca el material como disponible
     */
    public void marcarComoDisponible() {
        this.disponible = true;
    }
    
    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    /**
     * Representación en String del material
     * @return Información básica del material
     */
    @Override
    public String toString() {
        return String.format("%s - Código: %s, Título: '%s', Autor: %s, Disponible: %s",
                getTipo(), codigo, titulo, autor, disponible ? "Sí" : "No");
    }
}
