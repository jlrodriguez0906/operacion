package modelo;

public class Fraccion {
    //Atributos
    public int numerador;
    public int denominador;
    public String tipoFraccion;
    
    //Métodos

    @Override
    public String toString() {
        return numerador + "/" + denominador + " ["+tipoFraccion+"]";
    }
    
}
