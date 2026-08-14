import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);
    public ObjComidaRapida[][] LlenarRegistros(int n)
    {
        
        int IdPedido = 1;
        //System.out.println("Ingrese la cantidad de ventas: ");
        ObjComidaRapida[][] ventas = new ObjComidaRapida[n][n];
        for(int i = 0; i < ventas.length; i++)
        {
            for(int j = 0; j < ventas.length; j++)
            {
                ObjComidaRapida o = new ObjComidaRapida();
                Metodos m = new Metodos();
                o.setIdPedido(IdPedido);
                IdPedido++;
                int opcion = m.OpcionesMenuComida();
                switch(opcion)
                {
                    case 1:
                        o.setDescripcion("Salchipapas");
                        break;
                    case 2:
                        o.setDescripcion("Perro");
                        break;
                    case 3:
                        o.setDescripcion("Hamburguesa");
                        break;
                    case 4:
                        o.setDescripcion("Perra");
                        break;
                    
                    default:
                        System.out.println("Opción inválida");
                        break;
                }
                System.out.println("Ingrese la cantidad a llevar: ");
                o.setCantidad(sc.nextInt());
                System.out.println("Ingrese el precio: ");
                o.setPrecio(sc.nextDouble());
                o.setTotalPagar(o.getCantidad() * o.getPrecio());
                o.setEstado(0);
                ventas[i][j] = o;
            }

        }
       
        return ventas;

    }

    public void MostrarTurnosPendientes(ObjComidaRapida[][] ventas)
    {
        for(int i = 0; i < ventas.length; i++)
        {
            for(int j = 0; j < ventas.length; j++)
            {
                if(ventas[i][j].getEstado() == 0)
                {
                    System.out.println("Turno " + ventas[i][j].getIdPedido());
                    System.out.println("Descripción del pedido: " + ventas[i][j].getDescripcion());
                    System.out.println("Para una cantidad de: " + ventas[i][j].getCantidad());
                    System.out.println("Precio por unidad: " + ventas[i][j].getPrecio());
                    System.out.println("Total a pagar: " + ventas[i][j].getTotalPagar());
                }
            }
        }
    }

    public void MostrarTurnosDespachados(ObjComidaRapida[][] ventas)
    {
        for(int i = 0; i < ventas.length; i++)
        {
            for(int j = 0; j < ventas.length; j++)
            {
                if(ventas[i][j].getEstado() == 1)
                {
                    System.out.println("Turno " + ventas[i][j].getIdPedido());
                    System.out.println("Descripción del pedido: " + ventas[i][j].getDescripcion());
                    System.out.println("Para una cantidad de: " + ventas[i][j].getCantidad());
                    System.out.println("Precio por unidad: " + ventas[i][j].getPrecio());
                    System.out.println("Total a pagar: " + ventas[i][j].getTotalPagar());
                }
            }
        }
    }

    public ObjComidaRapida[][] Despachar(ObjComidaRapida[][] ventas)
    {
        System.out.println("Ingrese el turno a despachar: ");
        int turno = sc.nextInt();
        for(int i = 0; i < ventas.length; i++)
        {
            for(int j = 0; j < ventas.length; j++)
            {
                if(ventas[i][j].getIdPedido() == turno)
                {
                    ventas[i][j].setEstado(1);
                }
            }
        }
        return ventas;
    }

    public int OpcionesMenuPrincipal()
    {
        System.out.println("Bienvenidos a la comida rápida de Estructura de Datos");
        System.out.println("¿Qué desea realizar?");
        System.out.println("1. Ingresar registros");
        System.out.println("2. Mostrar pedidos pendientes por despachar");
        System.out.println("3. Mostrar pedidos despachados");
        System.out.println("4. Despachar pedido");
        System.out.println("5. Salir");
        
        return sc.nextInt();
    }

    public int OpcionesMenuComida()
    {
        System.out.println("Seleccione el pedido de su interés:");
        System.out.println("1. Salchipapas");
        System.out.println("2. Perro");
        System.out.println("3. Hamburguesa");
        System.out.println("4. Perra");
        
        return sc.nextInt();
    }
}
