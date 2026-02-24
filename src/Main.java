import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion=0;
        double alimento;
        mascota m1= new mascota();
        System.out.println("Nombre de mascota");
        m1.setNombre(teclado.next());
        System.out.println("especie de mascota");
        m1.setEspecie(teclado.next());
        System.out.println("edad de mascota");
        m1.setEdad(teclado.nextInt());
        System.out.println("peso de mascota");
        m1.setPeso(teclado.nextDouble());

        mascota m1_ini= m1;

        do{

            System.out.println("Seleccionar opcion\n 1)mostrrar informacion \n2)alimentar \n3)vacunar \n4)cumplir años \n5)mostrar informacion");
            opcion = teclado.nextInt();
            if (opcion == 1){
                System.out.println(m1_ini.toString());
            }
            if (opcion == 2) {
                System.out.println("Cuanta comida");
                alimento = teclado.nextDouble();
                if (alimento > 0) {
                    m1.alimentar(alimento);
                }
                else {
                    System.out.println("cantidad no valida");
                }

            }
            if (opcion == 3){
                m1.setVacunado(m1.vacunar());

            }
            if (opcion == 4){
                System.out.println("felicidades");
                m1.cumple();
            }

            if(opcion == 5){
                System.out.println(m1.toString());
            }


        }while (true);


    }
}