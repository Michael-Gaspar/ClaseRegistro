package ec.edu.espoch.claserecordregistro.Record;

public record Producto(String name, double price){
    
    public Producto {
        if(price<0){
            System.out.println("Ingresar valores negativos");
        }
    }
    
    public String displayInfo(){
        return "name" + name + "price" + price;
    }
}
