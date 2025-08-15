/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Santiago Lopez
 */
public class Persona {
    
    
    //Atributos
    
    private String Id;
    public String Nombre;
    //crear objeto para la asociacion
    public Perro objPerro;
    
    //Constructores

    public Persona() {
    }

    public Persona(String Id, String Nombre, Perro objPerro) {
        this.Id = Id;
        this.Nombre = Nombre;
        this.objPerro = objPerro;
    }
    
    //Setters y Getters

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public Perro getObjPerro() {
        return objPerro;
    }

    public void setObjPerro(Perro objPerro) {
        this.objPerro = objPerro;
    }
    
    
    
}
