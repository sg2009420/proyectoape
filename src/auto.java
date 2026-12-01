public class auto{
private String marca;
private String modelo;
private String color;
private int año;


 // Método constructor: exige nombre y edad al crear una Persona
    public auto(String marca,String modelo, String color,int año) {
        this.marca = marca;
        this.modelo =modelo;
        this.color =color;
        this.año=año;
    }

// Getter y Setter para nombre
public String getmodelo() {
    return modelo;
}

public void setmodelo(String nombre) {
    this.modelo = nombre;
}

// Getter y Setter para edad
public int getaño() {
    return año;
}

public void setaño(int edad) {
    this.año = edad;
}


}
