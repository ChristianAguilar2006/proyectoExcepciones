package club;

import java.util.Scanner;
import club.Socio.Tipo;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do{
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Ver lista de socios");
            System.out.println("7. Buscar un socio");
            System.out.println("8. Ver autorizados de un socio");
            System.out.println("9. Eliminar autorizado de un socio");
            System.out.println("10. Ver facturas de un socio");
            System.out.println("11. Verificar si se puede eliminar un socio");
            System.out.println("12. Contar socios VIP");
            System.out.println("13. Salir");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.next());
            sc.nextLine();
            switch (op){
                case 1:{

                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        System.out.println("INGRESE EL NOMBRE DEL SOCIO");
                        var nombre=sc.nextLine();
                        System.out.println("INGRESE EL TIPO DE MEMBRESIA VIP/REGULAR");
                        var t=sc.nextLine().toUpperCase();
                        Tipo tipo=Tipo.valueOf(t);
                        c.afiliarSocio(cedula,nombre,tipo);



                }break;
                case 2:{

                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        System.out.println("INGRESE EL NOMBRE DE LA PERSONA AUTORIZADA");
                        var nombreAutorizadp=sc.nextLine();
                        c.agregarAutorizadoSocio(cedula,nombreAutorizadp);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                }break;

                case 3:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedulaS=sc.nextLine();
                        System.out.println("INGRESE EL NUMERO DE FACTURA");
                        var facturaIndice=sc.nextInt();
                        sc.nextLine();
                        c.pagarFacturaSocio(cedulaS,facturaIndice);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                }break;

                case 4:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedulaS=sc.nextLine();
                        System.out.println("INGRESE EL NOMBRE DE LA PERSONA QUE CONSUME");
                        var nombreC=sc.nextLine();
                        System.out.println("INGRESE DETALLES O CONCEPTOS PARA LA FACTURA");
                        var concepto=sc.nextLine();
                        System.out.println("INGRESE EL VALOR DEL CONSUMO");
                        var consumoV=sc.nextDouble();
                        sc.nextLine();
                        c.registrarConsumo(cedulaS,nombreC,concepto,consumoV);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 5:{

                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        System.out.println("INGRESE EL VALOR A AUMENTAR");
                        var valorA=sc.nextDouble();
                        sc.nextLine();
                        c.aumentarFondosSocio(cedula,valorA);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                }break;
                case 6:{
                    System.out.println("LISTA DE SOCIOS:");
                    var listaSocios = c.darSocios();
                    if(listaSocios.isEmpty()){
                        System.out.println("No hay socios registrados.");
                    } else {
                        for(Socio s : listaSocios){
                            System.out.println(s.toString());
                        }
                    }
                }break;
                case 7:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO A BUSCAR");
                        var cedula=sc.nextLine();
                        Socio s = c.buscarSocio(cedula);
                        System.out.println("SOCIO ENCONTRADO: " + s.toString());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 8:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        var autorizados = c.darAutorizadosSocio(cedula);
                        System.out.println("AUTORIZADOS DEL SOCIO:");
                        for(String autorizado : autorizados){
                            System.out.println("- " + autorizado);
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 9:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        System.out.println("INGRESE EL NOMBRE DEL AUTORIZADO A ELIMINAR");
                        var nombreAutorizado=sc.nextLine();
                        c.eliminarAutorizadoSocio(cedula, nombreAutorizado);
                        System.out.println("Autorizado eliminado exitosamente.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 10:{
                    try {
                        System.out.println("INGRESE LA CEDULA DEL SOCIO");
                        var cedula=sc.nextLine();
                        var facturas = c.darFacturasSocio(cedula);
                        if(facturas.isEmpty()){
                            System.out.println("El socio no tiene facturas pendientes.");
                        } else {
                            System.out.println("FACTURAS DEL SOCIO:");
                            for(int i = 0; i < facturas.size(); i++){
                                System.out.println(i + ". " + facturas.get(i).toString());
                            }
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }break;
                case 11:{
                    System.out.println("INGRESE LA CEDULA DEL SOCIO");
                    var cedula=sc.nextLine();
                    boolean puedeEliminar = c.sePuedeEliminarSocio(cedula);
                    if(puedeEliminar){
                        System.out.println("El socio puede ser eliminado.");
                    } else {
                        System.out.println("El socio NO puede ser eliminado.");
                    }
                }break;
                case 12:{
                    int cantidadVIP = c.contarSociosVIP();
                    System.out.println("Cantidad de socios VIP: " + cantidadVIP);
                }break;
                case 13:{
                    System.out.println("Gracias!");
                }break;
                default:
                    System.out.println("opcion invalida");
            }

        }while(op!=13);

        sc.close();
    }
}