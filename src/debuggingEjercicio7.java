
public class debuggingEjercicio7 {
    public static void main(String[] args) {
        int cantidadVendida =5;
        double precioUnitario = 4500;
        double subtotal=0;
        double total = cantidadVendida *precioUnitario;
        boolean aplicaDescuento = (total > 20000);
        if (aplicaDescuento == true) {
            subtotal = total - (total * 0.10); //nueva variable creada subtotal
        }
        System.out.println("Total con descuento: " + subtotal);
    }
}



