import java.util.Scanner;

public class Senhacofre {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        int senhaReal = 12345;
        int senha = 0;
        int repetir = 0;

        while (repetir == 0){
            System.out.printf ("Digite a senha de 5 números: ");
            senha = entrada.nextInt();
            if (senha == senhaReal){
                System.out.printf ("Open door");
                repetir = 1;
            }

        }
    }
}

