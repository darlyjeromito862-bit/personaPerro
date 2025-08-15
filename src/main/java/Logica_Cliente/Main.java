/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_Cliente;

import Logica_Negocio.Perro;
import Logica_Negocio.Persona;
import java.util.Scanner;

/**
 *
 * @author Santiago Lopez
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nombre, raza;
        String id, nombre_per;
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite el nombre del perro");
        nombre=scan.nextLine();
        
        System.out.println("Digite la raza del perro");
        raza=scan.nextLine();
        
        //Crear objeto de tipo perro
        
        Perro objpPerro= new Perro(nombre, raza);
        
        System.out.println("Digite el id de la persona");
        id=scan.nextLine();
        
        System.out.println("Digite el nombre de la persona");
        nombre_per= scan.nextLine();
        
        //crear objeto de tipo persona
        
        Persona objPersona= new Persona(id, nombre_per, objpPerro);
        
        System.out.println("El nombre de la persona es:"+"\t"+objPersona.getNombre());
        System.out.println("El id de la persona es:"+"\t"+objPersona.getId());
        System.out.println("El perro de la persona es:"+"\t"+objPersona.getObjPerro().getNombre());
        System.out.println("La raza del perro de la persona es:"+"\t"+objPersona.getObjPerro().getRaza());
    }
    
}
