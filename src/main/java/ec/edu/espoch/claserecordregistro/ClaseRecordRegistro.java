package ec.edu.espoch.claserecordregistro;

import ec.edu.espoch.claserecordregistro.Record.Persona;
import ec.edu.espoch.claserecordregistro.Record.Producto;

public class ClaseRecordRegistro {

    public static void main(String[] args) {
        
        Persona persona = new Persona("Maicol GG", 21);
        System.out.println("Dato uno: "+ persona.name());
        System.out.println("Dato dos: "+ persona.age());
        
        Producto producto= new Producto("Maiz", -20);
        producto.displayInfo();
    }
}
