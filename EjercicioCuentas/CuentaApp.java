public class CuentaApp {

    public static void main(String[] args) {
        
        Cuenta cuenta_1 = new Cuenta("Andres Robles");
        Cuenta cuenta_2 = new Cuenta("Agustin Beltran",  300);
        Cuenta cuenta_3 = new Cuenta("Sergio Doran", -400);
        Cuenta cuenta_4 = new Cuenta("Pedro Paramo",  0);
        Cuenta cuenta_5 = new Cuenta("Jose Rodriguez",  50);

        System.out.println(cuenta_1);
        System.out.println(cuenta_2);
        System.out.println(cuenta_3);
        System.out.println(cuenta_4);
        System.out.println(cuenta_5);
        System.out.println("------------------");

        //Ingresa dinero
        cuenta_1.ingresar(300);
        cuenta_4.ingresar(500);

        System.out.println(cuenta_1);
        System.out.println(cuenta_4);
        System.out.println("------------");
        System.out.println("");

        //retirar dinero
        cuenta_2.retirar(150);
        cuenta_5.retirar(12);

        System.out.println(cuenta_2);
        System.out.println(cuenta_5);
    }
    
}
