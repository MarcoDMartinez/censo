import java.util.Scanner;

public class registro {
    
    public static void main(String[] args) {
        
        final int EDADMINIMA = 1;
        int edad;

        int nino = 0;
        int nina = 0;
        int jovenh = 0;
        int jovenm = 0;
        int adultojovenh = 0;
        int adultojovenm = 0;
        int adultoh = 0;
        int adultom = 0;
        int adultomayorh = 0;
        int adultomayorm = 0;

        char sexo;
        int hombres = 0;
        int mujeres = 0;

        char opcion = 's';

        Scanner scanner = new Scanner(System.in);

        while (opcion !='n') {

            System.out.println("--- CENSO DE PERSONAS EN EL PARQUE ---");
            System.out.println("-- LEA CON ATENCIÓN LAS INDICACIONES --");
            System.out.println(" ");
            System.out.println("Escriba 's' para registrar a alguien nuevo.");
            System.out.println("Escriba 'n' para salir del programa");
            opcion = scanner.next().charAt(0);

            switch (opcion) {
                case 's':

                System.out.println("Ingrese la edad de la persona: ");
                edad = scanner.nextInt();

                System.out.println("Ingrese el género utilizando la siguiente forma: ");
                System.out.println("H = Hombre");
                System.out.println("M = Mujer");
                System.out.println(" ");
                sexo = scanner.next().charAt(0);

                switch (sexo) {
                    case 'H':

                    if (edad > EDADMINIMA && edad <= 15){

                        System.out.println("Eres un niño");
                        nino++;

                    } else {
                        if (edad > EDADMINIMA && edad <= 21) {

                            System.out.println("Eres un joven Hombre.");
                            jovenh++;
                            
                        } else {
                            if (edad > EDADMINIMA && edad <= 30){

                                System.out.println("Eres un adulto joven Hombre.");
                                adultojovenh++;

                            } else {
                                if (edad > EDADMINIMA && edad <=60) {
                                    
                                    System.out.println("Eres un adulto Hombre.");
                                    adultoh++;
                                    
                                } else {
                                    if (edad > EDADMINIMA && edad > 60){

                                        System.out.println("Eres una persona de la tercera edad Hombre.");
                                        adultomayorh++;

                                    } else {

                                        System.out.println("Edad Invalida.");

                                    }
                                }
                            }
                        }
                    }

                    hombres++;
                        
                        break;

                    case 'M':

                    if (edad > EDADMINIMA && edad <= 15) {

                        System.out.println("Eres una niña");
                        nina++;
                        
                    } else {
                        if (edad > EDADMINIMA && edad <= 21) {

                            System.out.println("Eres una joven Mujer.");
                            jovenm++;
                            
                        } else {
                            if (edad > EDADMINIMA && edad <= 30) {
                                
                                System.out.println("Eres una adulta joven Mujer.");
                                adultojovenm++;

                            } else {
                                if (edad > EDADMINIMA && edad <=60) {

                                    System.out.println("Eres una adulta Mujer.");
                                    adultom++;
                                    
                                } else {

                                    if (edad > EDADMINIMA && edad > 60) {

                                        System.out.println("Eres una persona de la tercera edad Mujer.");
                                        adultomayorm++;
                                        
                                    } else {

                                        System.out.println("Edad invalida.");
                                    }
                                }
                            }
                        }
                    }

                    mujeres++;
                
                    default:

                    System.out.println("Genero no valido, intente de nuevo.");

                        break;
                }
                    
                    break;

                case 'n':

                System.out.println("---- Reporte Final ---- ");
                System.out.println(" ");
                System.out.println("Niños: "+ nino);
                System.out.println("Niñas: "+ nina);
                System.out.println(" ");
                System.out.println("Joven Hombre: "+ jovenh);
                System.out.println("Joven Mujer: "+ jovenm);
                System.out.println(" ");
                System.out.println("Adulto Joven Hombre: "+ adultojovenh);
                System.out.println("Adulto Joven Mujer: "+ adultojovenm);
                System.out.println(" ");
                System.out.println("Adulto Hombre: "+ adultoh);
                System.out.println("Adulto Mujer: "+ adultom);
                System.out.println("Persona de la tercera edad Hombre: "+ adultomayorh);
                System.out.println("Persona de la tercera edad Mujer: "+ adultomayorm);
                System.out.println(" ");
                System.out.println("Hombres totales: "+ hombres);
                System.out.println("Mujeres totales: "+ mujeres);
                
                    break;

                default:

                System.out.println("Opción invalida, intente de nuevo.");
                    break;
            }
            
        }

    }
}
