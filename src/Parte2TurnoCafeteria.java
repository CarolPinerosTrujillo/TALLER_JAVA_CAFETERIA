public class Parte2TurnoCafeteria {
    public static void main(String[] args) {

        String[] nombres = {"Café americano", "Capuchino", "Jugo naranja", "Tostada", "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        char[] categorias = {'B', 'B', 'F', 'C', 'P'};

        int[] pedidoProducto = {0, 2, 1, 4, 0, 3};
        int[] pedidoCantidad = {2, 1, 3, 1, 1, 2};

        // =========================
        // TAREA 4 — APERTURA DE CAJA
        // =========================


        double montoApertura;
        int intento = 0;

        do {
            if (intento == 0) {
                montoApertura = -100; // valor inválido forzado
            } else {
                montoApertura = 50000; // valor válido
            }

            System.out.println("Intento apertura: $" + montoApertura);
            intento++;

        } while (montoApertura <= 0);
        System.out.println("APERTURA DE CAJA ");
        System.out.println("Caja abierta correctamente con $" + montoApertura);
        System.out.println("====================================");

        // =========================
        // VARIABLES DE CONTROL
        // =========================
        int inventarioBrownie = 10;
        int pedidosProcesados = 0;
        double totalRecaudado = 0;

        double mayorValor = 0;
        int pedidoMayor = 0;

        // =========================
        // TAREA 1,2,3 — PROCESAMIENTO
        // =========================
        for (int i = 0; i < pedidoProducto.length; i++) {

            int indiceProducto = pedidoProducto[i];
            int cantidad = pedidoCantidad[i];

            String nombre = nombres[indiceProducto];
            double precio = precios[indiceProducto];
            char categoria = categorias[indiceProducto];

            System.out.println("Pedido #" + (i + 1));

            // =========================
            // TAREA 3 — INVENTARIO BROWNIE
            // =========================
            if (indiceProducto == 4) { // Brownie
                if (cantidad > inventarioBrownie) {
                    System.out.println("Producto agotado: Brownie");
                    System.out.println("-----------------------------");
                    continue; // NO se cobra ni procesa
                } else {
                    inventarioBrownie -= cantidad;
                }
            }

            double subtotal = precio * cantidad;

            // SWITCH categoría
            String descripcionCategoria = "";

            switch (categoria) {
                case 'B':
                    descripcionCategoria = "Bebida caliente";
                    break;
                case 'F':
                    descripcionCategoria = "Bebida fría";
                    break;
                case 'C':
                    descripcionCategoria = "Comida";
                    break;
                case 'P':
                    descripcionCategoria = "Postre";
                    break;
                default:
                    descripcionCategoria = "Desconocida";
            }

            // =========================
            // TAREA 2 — DESCUENTO
            // =========================
            double total = subtotal;
            boolean aplicaDescuento = false;

            if (subtotal > 12000) {
                total = subtotal - (subtotal * 0.10);
                aplicaDescuento = true;
            }

            // =========================
            // IMPRESIÓN
            // =========================
            System.out.println("Producto: " + nombre);
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Categoría: " + descripcionCategoria);
            System.out.println("Subtotal: $" + subtotal);

            if (aplicaDescuento) {
                System.out.println("Descuento aplicado: 10%");
            } else {
                System.out.println("No aplica descuento");
            }

            System.out.println("Total a pagar: $" + total);

            // =========================
            // ACUMULADORES (REPORTE)
            // =========================
            pedidosProcesados++;
            totalRecaudado += total;

            if (total > mayorValor) {
                mayorValor = total;
                pedidoMayor = i + 1;
            }

            System.out.println("-----------------------------");
        }

        // =========================
        // TAREA 5 — REPORTE FINAL
        // =========================
        System.out.println("========= REPORTE =========");
        System.out.println("Pedidos procesados: " + pedidosProcesados);
        System.out.println("Total recaudado: $" + totalRecaudado);
        System.out.println("Pedido con mayor valor: #" + pedidoMayor + " ($" + mayorValor + ")");
    }
}

