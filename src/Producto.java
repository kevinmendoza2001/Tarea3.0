public class Producto {
    String nombre;
    Double precio;
    int cantidad;

    /*///  VACIO
    public Producto(){

    }*/
    ///  CON PARAMETROS
    public Producto(String nombreComprador){
        this.nombre = nombreComprador;
    }
    ///  SIN PARAMETROS
    public Producto(){
        this.precio = 25.999;
    }
}
