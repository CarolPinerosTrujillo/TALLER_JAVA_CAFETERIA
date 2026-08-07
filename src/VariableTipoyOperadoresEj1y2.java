public class VariableTipoyOperadoresEj1y2 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 1 - DEFINIR VARIABLES");
        String nombreProducto = "Pantalon";
        double precioUnitario = 80.500;
        int cantidadInventario = 100 ;
        boolean estaDisponibleHoy = true ;
        char codigoProducto = 'A';
        System.out.println(String.format("Nombre del producto: %s",nombreProducto));
        System.out.println(String.format("Precio del producto: %.2f",precioUnitario));
        System.out.println(String.format("Cantidad del producto en Inventario: %d",cantidadInventario));
        System.out.println(String.format("Disponible hoy %b",estaDisponibleHoy));
        System.out.println(String.format("Codigo del producto: %c",codigoProducto));


        System.out.println("EJERCICIO 2 - CICLO IF ");
        double subtotal = 42500;
        double porcentajeDescuento = 0.15 ;
        boolean aplicaDescuento = false;
        double totalDescuento =0 ;
        double total = 0;
        if (subtotal > 30000) {
            aplicaDescuento = true;
            totalDescuento = subtotal*porcentajeDescuento;
            total =    subtotal - totalDescuento;
        }else {
            total =subtotal;
        }
        System.out.printf("Aplica Descuento: %b %n",aplicaDescuento);
        System.out.printf("Valor del descuento: %.2f %n",totalDescuento);
        System.out.printf("Total a P agar: $%.2f %n",total);

    }
}
