
package teatromorodos;

import java.util.Scanner;

public class TeatroMoroDos {

 
    //VARIABLES ESTATICAS GLOBALES
    static String nombreLugar ="Teatro Moro";
    static int capacidadTeatro = 60;
    static int cantEntradasVendidas=0;
    static int totalIngresos =0;
    
      //ARREGLOS DE INSTANCIA POR VENTA DE ENTRADA
    static int[]numeroEntrada = new int [capacidadTeatro];
    static String[]ubicacionEntrada = new String [capacidadTeatro];
    static boolean[]dctoEstudiante = new boolean[capacidadTeatro];
    static boolean[]dctoTerceraEdad = new boolean[capacidadTeatro];
    static double[]precioFinal = new double[capacidadTeatro];
    
    //ARREGLOS PARA UBICACIONES
    static String[]ubicacionesDisponibles = {"VIP","PLATEA","GENERAL"};
    static int[]capacidadUbicaciones={18,18,24};
    static int[]valorUbicaciones={35000,25000,15000};
    static int[]ventasPorUbicacion={0,0,0};
    
//FUNCION PARA OBTENER EL INDICE DE UBICACIONES
public static int indiceUbicaciones(String sector){
    for(int i=0;i<ubicacionesDisponibles.length;i++){
        if(ubicacionesDisponibles[i].equalsIgnoreCase(sector)){
            return i;}
        }return -1; //Indice no encontrado.
    }     
    
public static void main(String[] args) {
    Scanner tc =new Scanner(System.in); 
    int opcion =-1;
         
    System.out.print("===..::Bienvenido al sistema de compra de entradas de "+nombreLugar+"::..===");
   
do{
    mostrarMenu(); 
    System.out.println("Selecciona una opcion: ");
    
    //APLICACION DE EXCEPCIONES
    String entradaUser = tc.nextLine().trim();
    
    if(entradaUser.isEmpty()){System.out.println("Debe indicar alguna de las opciones.");
    continue;
    }
    
    try{opcion = Integer.parseInt(entradaUser);
     if(opcion < 0||opcion >4 ){System.out.println("Opcion no valida.Reintente");
     continue;}    
    }catch(NumberFormatException e){System.out.println("Opcion no valida.Reintente con un numero.");}
          
          
    switch(opcion){
        case 1: ventaEntradas(tc);
        break;
        
        case 2: resumenVentas();
        break;
        
        case 3: imprimeBoleta(tc);
        break;
        
        case 4: ingresoTotal();
        break;
        
        case 0: System.out.println("Gracias por usar el Programa. Hasta luego.");
        break;
        
        default: System.out.println("La opcion ingresada no es valida");
    }
    
}while(opcion!=0);

    tc.close();    
}

public static void mostrarMenu(){
    System.out.println("\n===..::MENU::..===");
    System.out.println("1.Comprar Entrada\n2.Resumen de ventas.\n3.Imprimir Boleta.\n4.Calculo total de ingresos.\n0.Salir");
    System.out.print("Selecciona una opcion para continuar:");
    }          

public static void ventaEntradas(Scanner tc){
    if(cantEntradasVendidas>=capacidadTeatro){System.out.println("Lo Sentimos! No quedan entradas a la venta.");
    return;
}

    System.out.println("\n..::Ubicaciones Disponibles::..");
    for(int i=0;i < ubicacionesDisponibles.length;i++){
    System.out.println(ubicacionesDisponibles[i]+" ");
}
    System.out.println("\nElige tu ubicacion: ");
    String ubicacionElegida = tc.nextLine().toUpperCase();
   
    int indiceSector = indiceUbicaciones(ubicacionElegida);
    if(indiceSector==-1){System.out.println("La ubicacion no es valida.");
    return;
}
    int ubicacionDisponible = capacidadUbicaciones[indiceSector] - ventasPorUbicacion[indiceSector];
    if(ubicacionDisponible<=0){System.out.println("No hay entradas disponibles en esta ubicacion");
    return;
}
    
    System.out.println("Favor Ingresa tu Edad");
    String edadUser = tc.nextLine().trim();
   
    if(edadUser.isEmpty()){System.out.println("Debe indicar su edad.");
    return;
    }
    int edad= -1;
    
    try{edad = Integer.parseInt(edadUser);    
    }catch(NumberFormatException e){System.out.println("Edad invalida. Debe ingresar numeros");
    return;
    }
    if(edad<=0){System.out.println("Edad no puede ser 0");
    return;}
 
    boolean terceraEdad = edad>=60;
    
    System.out.println("Eres Estudiante?(S/N)");
    String respuestaEdad = tc.nextLine().trim().toUpperCase();
    boolean estudiante = respuestaEdad.equals("S");
    
    double precioBase = valorUbicaciones[indiceSector];
    double dctoEdad = 0;
    //DE CUMPLIR CON AMBAS CARACTERISTICAS SE AGREGA UN DCTO DEL 25%
    if(terceraEdad && estudiante){dctoEdad = 0.25;
    }else if(terceraEdad){dctoEdad = 0.15;
     }else if(estudiante){dctoEdad =0.10;}
    
    double precioConDcto = precioBase * (1 - dctoEdad);
    
    //GUARDAR LA VENTA EN UN ARREGLO. 
    int datoGuardado = cantEntradasVendidas; 
   
    numeroEntrada[datoGuardado] = cantEntradasVendidas+1;
    ubicacionEntrada[datoGuardado] = ubicacionesDisponibles[indiceSector];
    dctoEstudiante[datoGuardado] = estudiante;
    dctoTerceraEdad[datoGuardado] = terceraEdad;
    precioFinal[datoGuardado] = precioConDcto;
    
    //ACTUALIZACIONES DE VENTAS Y MONTOS TOTALES
    ventasPorUbicacion[indiceSector]++;
    cantEntradasVendidas++;
    totalIngresos+= precioConDcto;
    
    //DESDE AQUI SE UTILIZA LA INFORMACION GUARDADA EN EL ARREGLO
    System.out.println("Has comprado tu entrada con exito!");
    System.out.println("Numero de Entrada: "+numeroEntrada[datoGuardado]);
    System.out.println("Ubicacion: "+ubicacionEntrada[datoGuardado]);
    System.out.println("Descuento Aplicado: ");
    if(terceraEdad && estudiante){System.out.println("Tercera Edad + Estudiante(25%)");
     }else if(terceraEdad){System.out.println("Tercera Edad (15%)");
      }else if(estudiante){System.out.println("Estudiante(10%)");
       }else{System.out.println("No aplica a descuento.");}
    
    System.out.println("Precio Final: $"+precioFinal[datoGuardado]);
    System.out.println("Gracias por su compra!.");

    
} 
//FIN DE VENTA DE ENTRADAS
    
public static void resumenVentas(){
    if(cantEntradasVendidas==0){System.out.println("Aun no se realizan ventas");
    return;
    }
    
    System.out.println("\n..::Resumen de Ventas::..");
     for (int i=0; i < ubicacionesDisponibles.length; i++){
    System.out.println("Ubicacion "+ubicacionesDisponibles[i]+": "+ventasPorUbicacion[i]+ " entradas vendidas");   
    }
    System.out.println("Total de entradas vendidas: " + cantEntradasVendidas);
    System.out.println("Total de ingresos $"+ totalIngresos);
}//FIN RESUMEN VENTAS

    public static void imprimeBoleta(Scanner tc){
    if (cantEntradasVendidas == 0){System.out.println("No hay entradas registradas.");
    return;
    }
    System.out.println("Indica el numero de tu entrada para imprimir tu boleta");
    String numEntradaUser =tc.nextLine().trim();
        
    if(numEntradaUser.isEmpty()){System.out.println("Debe ingresa el numero de entrada");
    return;
    }
    int numEntrada=-1;
    
    try{numEntrada = Integer.parseInt(numEntradaUser);
    }catch(NumberFormatException e){System.out.println("Opcion no valida.Reintente con un numero.");
    return;
    }
     
    boolean encontrada = false;
     for (int i = 0; i < cantEntradasVendidas; i++){
      if(numeroEntrada[i]== numEntrada){
    
    System.out.println("\n..::Boleta::..");
    System.out.println("Numero de Entrada: "+numeroEntrada[i]);
    System.out.println("- Ubicacion: "+ubicacionEntrada[i]);
    System.out.println("Descuento Aplicado: ");
    if(dctoEstudiante[i]&& dctoTerceraEdad[i]){System.out.println("Tercera Edad + Estudiante(25%)");
     }else if(dctoEstudiante[i]){System.out.println("Estudiante (10%)");
      }else if(dctoTerceraEdad[i]){System.out.println("Tercera Edad (15%)");
       }else {System.out.println("No aplica descuento.");}
    
    System.out.println("Precio Final: $"+precioFinal[i]);
    encontrada=true;
    break;
    }   
  }
    if(!encontrada){System.out.println("Numero de entrada no encontrado");} 
}//FIN DE IMPRESION DE BOLETA
    
public static void ingresoTotal(){
    if(cantEntradasVendidas==0){System.out.println("No se han registrado ventas aun");
    return;
    }
    System.out.println("\n..::Calculo de ingresos totales::..");
    for (int i = 0; i < ubicacionesDisponibles.length; i++){
     int cantVentas = ventasPorUbicacion[i];
     int precioUnidad = valorUbicaciones[i];
     int ingresoPorSector = cantVentas * precioUnidad;
     
    System.out.println("Ubicacion: " + ubicacionesDisponibles[i]); 
    System.out.println("- Entradas Vendidas: "+cantVentas);
    System.out.println("- Ingreso Bruto(sin dcto): $"+ingresoPorSector);    
}
    System.out.println("\n Total Recaudado(aplica descuentos): $"+totalIngresos);} 
}


