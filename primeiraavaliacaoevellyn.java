import java.util.Scanner;

public class primeiraavaliacaoevellyn {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Primeira nota:");
        double primeiranota = input.nextDouble();

        System.out.print("Segunda nota:");
        double segundanota = input.nextDouble();

        System.out.print("Terceira nota:");
        double terceiranota = input.nextDouble();

        System.out.print("Quarta nota:");
        double quartanota = input.nextDouble();

        System.out.print("Quinta nota:");
        double quintanota = input.nextDouble();

        System.out.print("Sexta nota:");
        double sextanota = input.nextDouble();

        System.out.print("Setima nota:");
        double setimanota = input.nextDouble();

        System.out.print("Oitava nota:");
        double oitavanota = input.nextDouble();

        double media1bimestre = (primeiranota + segundanota)/2;;
        System.out.println("O resultado do primeiro bimestre é:" + media1bimestre);

        double media2bimestre = (terceiranota + quartanota)/2;;
        System.out.println("O resultado do segundo bimestre é:" + media2bimestre);

        double media3bimestre = (quintanota + sextanota)/2;;
        System.out.println("O resultado do terceiro bimestre é:" + media3bimestre);

        double media4bimestre = (setimanota + oitavanota)/2;
        System.out.println("O resultado do quarto bimestre é:" + media4bimestre);

        double media1semestre = (media1bimestre + media2bimestre)/2;;
        System.out.println("O resultado do primeiro semestre é:" + media1semestre);

        double media2semestre = (media3bimestre + media4bimestre)/2;;
        System.out.println("O resultado do primeiro semestre é:" + media2semestre);

        double mediaFinal = (media1semestre + media2semestre)/2;;
        System.out.println("O resultado da media final é:" + mediaFinal);

    }
}
