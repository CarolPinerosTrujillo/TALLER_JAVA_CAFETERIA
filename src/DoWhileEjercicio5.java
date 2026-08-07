public class DoWhileEjercicio5 {
    public static void main(String[] args) {

        double monto;
        int intento=0;
        do {
            if (intento==0){
                monto=-100;  //valor invalido
            }else{
                monto = 50000;//valor valido

                System.out.println("Monto Ingresado: $"+monto );
            }

            if (monto <=0){
                System.out.println("Monto Invalido, ingresa de nuevo. ");
            }
            intento++;
        } while(monto<=0);
        System.out.println("Apertura de caja valida con: $"+monto);


    }
}
