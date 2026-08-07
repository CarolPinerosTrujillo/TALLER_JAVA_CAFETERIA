public class WhileEjercicio4 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 4 - WHILE ");

        int inventario =50;
        int consumoUnidades=2;


        while(inventario >=10){
            inventario -= consumoUnidades;
            System.out.println("Inventario restante:"+inventario);
        }
        System.out.println("Bajo inventario, se detienen los pedidos");

    }
}

