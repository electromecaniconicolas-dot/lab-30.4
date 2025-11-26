import java.util.Scanner;

public class Ejercicio {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.print("Ingrese su nombre de usuario: ");
        nombreUsuario = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        System.out.print("Ingrese su saldo en la cuenta: ");
        saldoCuenta = sc.nextDouble();

        sc.nextLine();

        System.out.print("¿Es usuario premium? : ");
        esPremium = sc.nextBoolean();


        boolean accesoExclusivo;
        accesoExclusivo = (edad >= 18) && esPremium;

        boolean calificaPromocion;
        calificaPromocion = (saldoCuenta > 1000) || (edad < 25);

        boolean perfilIncompleto;
        perfilIncompleto = (saldoCuenta == 0) || (!nombreUsuario.equals("invitado"));

        boolean perfilActivoTotal;
        perfilActivoTotal = (!perfilIncompleto) && (accesoExclusivo || calificaPromocion);

        System.out.println("\n---- RESULTADOS ----");
        System.out.println("Acceso Exclusivo: " + accesoExclusivo);
        System.out.println("Califica para Promoción: " + calificaPromocion);
        System.out.println("Perfil Incompleto: " + perfilIncompleto);
        System.out.println("Perfil Activo Total: " + perfilActivoTotal);

        sc.close();
    }
}
