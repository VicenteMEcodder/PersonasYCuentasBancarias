package Clases;
public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad, double altura) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public void setNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int nuevaEdad) {
        this.edad = nuevaEdad;
    }
    public void Despliegainformacion() {
        System.out.println(nombre + ", " + edad+" años");
    }
    
}
