public class SwitchEjercicio3 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 3 - SWITCH ");
        //CATEGORIAS B-BEBIDA CALIENTE , F- BEBIDA FRIA, C-COMIDA , P-POSTRE
        char categoria = 'C';
        String IVA = "";
        String descripcionCategoria = "";
        switch (categoria){
            case 'B':
                IVA = "0%";
                descripcionCategoria="Bebidas Calientes";
                break;
            case 'F':
                IVA= "5%";
                descripcionCategoria="Bebidas frias";
                break;
            case 'C' :
                IVA="8%";
                descripcionCategoria="Comida";
                break;
            case 'P':
                IVA="8%";
                descripcionCategoria="Postre";
                break;
            default:
                IVA="No definido";
                descripcionCategoria="Categoria no identificada";
        }

        System.out.println(String.format("Categoria: %s",categoria));
        System.out.println(String.format("Descripcion: %s",descripcionCategoria));
        System.out.println(String.format("IVA: %s",IVA));

    }
}
