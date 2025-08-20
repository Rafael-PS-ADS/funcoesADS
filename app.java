import java.util.Scanner;

public class App {
    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        int idade1 = Ola(2000, "Bruno");
        int idade2 = Ola(1990, "Joao");
        int idade3 = Ola(2010, "Maria");

        System.out.println("\n\n");
        System.out.println("A idade do Bruno é " + idade1);
        System.out.println("A idade do Joao é " + idade2);
        System.out.println("A idade da Maria é " + idade3);
    }
    

    public static int Ola(int anoNasc, String nome) {
        System.out.println("Oie " + nome);
        System.out.println("tudo bem?");
        System.out.println("---");

        int idade = 2025 - anoNasc;
        return idade;
    }
    

    
}
