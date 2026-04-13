public class Main{
    static void main(String[]args) {
        /*EJERCICIO 1 - CLASE LIBRO
        Libro libro1 = new Libro("La divina comedia","Dante Alighieri", 1304);
        libro1.imprimirInfo();
        System.out.println("------------------------------------------");
        Libro libro2 = new Libro("El niño del pijama de rayas", "John Boyne", 2006);
        libro2.imprimirInfo();*/
        /*EJERCICIO 2 - TIPOS DE CONSTRUCTORES
        Tomar en cuenta que no se puede imprimir a la vez un vacio y
        sin parametros, por eso están comentados tanto en la clase
        producto y el main para que funcionen*/
        /*Producto producto1 = new Producto();
        System.out.println("VACÍO --> " + producto1.cantidad);*/
        Producto producto2 = new Producto("Kevin Mendoza");
        Producto producto3= new Producto();
        System.out.println("------------------");
        System.out.println("CON PARAMETROS --> Comprador: " + producto2.nombre);
        System.out.println("------------------");
        System.out.println("SIN PARAMETROS --> Precio vehículo: " + producto3.precio);
    }
}
