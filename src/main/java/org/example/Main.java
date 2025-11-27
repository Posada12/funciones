package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner leer = new Scanner(System.in);

        System.out.print("Digita el nombre completo del empleado 👌: ");
        String nombres = leer.nextLine();

        System.out.print("Digite el numero de documento del empleado: ");
        String documento = leer.nextLine();

        System.out.print("Digite el correo del empleado: ");
        String correo = leer.nextLine();

        System.out.print("Digite la direccion del empleado: ");
        String direccion = leer.nextLine();

        System.out.print("Numero de la cuenta bancaria: ");
        String numeroCuenta = leer.nextLine();

        System.out.print("Salario mensual del empleado: ");
        Double salarioMensual = leer.nextDouble();

        System.out.print("Valor horas extras: ");
        Double valorExtra = leer.nextDouble();

        System.out.print("Cantidad horas extras: ");
        Integer cantidadExtras = leer.nextInt();

        //llamando a calcular cesantias
        Double cesantias =calcular_cesantias(salarioMensual,360);

        //calcular a calcular intereses de cesantias
        Double interesesCesantias =calcular_intereses_cesantias(salarioMensual);

        //llamando a calcular prima de servicios
        Double prima=calcular_prima_servicios(salarioMensual, 360);

        //llamando a calcular vacaciomes
        Double vacaciones=calcular_vacaciones(salarioMensual);

        Double totalLiquidacion= cesantias+interesesCesantias+prima+vacaciones;

        //SALIDAS
        System.out.println("Cesantias: $"+ cesantias);
        System.out.println("intereses cesantias: $"+interesesCesantias);
        System.out.println("prima: $"+ prima);
        System.out.println("Vacaciones: $"+ vacaciones);
        System.out.println("\nTotal: $"+totalLiquidacion);


    }

    //FABRICA DE FUNCIONES
    public static Double calcular_cesantias(Double salarioMensual, Integer diasTrabajados){
        Double cesantias=salarioMensual*(diasTrabajados/360);
        return cesantias;



    }

    public static Double calcular_intereses_cesantias (Double salarioMensual){
        Double intereses=salarioMensual*0.12;
        return intereses;


    }

    public static Double calcular_prima_servicios(Double salarioMensual, Integer diasTrabajados){
        Double prima=salarioMensual*(diasTrabajados/360);
        return prima;
    }

    public static Double calcular_vacaciones(Double salarioMensual){
        Double vacaciones= salarioMensual*0.5;
        return vacaciones;
    }



}

