import java.util.Scanner;
import entities.IMC;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    IMC imc = new IMC();

    System.out.println("Digite seu nome: ");
    imc.nome = sc.nextLine();
    System.out.print("Digite sua altura: ");
    imc.altura = sc.nextDouble();
    System.out.print("Digite sua peso: ");
    imc.peso = sc.nextDouble();
    System.out.println(imc);
    }
}