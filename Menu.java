import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la dimensión de la matriz: ");
        int n = sc.nextInt();
        ObjComidaRapida[][] ventas = new ObjComidaRapida[n][n];
        Metodos m = new Metodos();
        boolean continuar = true;
        while (continuar)
        {
            int opt = m.OpcionesMenuPrincipal();
            switch (opt) 
            {
                case 1:
                    ventas = m.LlenarRegistros(n);
                    break;
                case 2:
                    System.out.println("Pedidos pendientes por despachar: ");
                    m.MostrarTurnosPendientes(ventas);
                    break;
                case 3:
                    System.out.println("Pedidos despachados: ");
                    m.MostrarTurnosDespachados(ventas);
                    break;
                case 4:
                    ventas = m.Despachar(ventas);
                    break;
                case 5:
                    System.out.println("Que tenga un buen día");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        }
        sc.close();

    }
    
}
