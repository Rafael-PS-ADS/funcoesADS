import java.util.Scanner;

public class Ex2 {
    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.println("-- CHURRASCO --");

        int pessoas = pedirInt("Informe a qtd de pessoas:");

        double carneKg = calcularKilos("carne", pessoas);
        double linguicaKg = calcularKilos("linguiça", pessoas);
        double frangoKg = calcularKilos("frango", pessoas);

        double carneR$ = calcularPreco("carne", carneKg);
        double linguicaR$ = calcularPreco("linguiça", linguicaKg);
        double frangoR$ = calcularPreco("frango", frangoKg);

        double total = carneR$ + linguicaR$ + frangoR$;
        double porPessoa = total / pessoas;

        exibir(carneKg, linguicaKg, frangoKg,
               carneR$, linguicaR$, frangoR$, 
               total, porPessoa);
    }
    


    


    public static double calcularKilos(String alimento, int pessoas) {
        if (alimento.equals("carne")) {
            return pessoas * 0.3;
        } 
        else if (alimento.equals("linguiça")) {
            return pessoas * 0.2;
        } 
        else if (alimento.equals("frango")) {       
            return pessoas * 0.15;
        }
        else {
            return 0;
        }
    }
    
    public static double calcularPreco(String alimento, double kilos) {
        if (alimento.equals("carne")) {
            return kilos * 50;
        } 
        else if (alimento.equals("linguiça")) {
            return kilos * 28;
        } 
        else if (alimento.equals("frango")) {
            return kilos * 22;
        } 
        else {
            return 0;
        }
    }

    
    public static int pedirInt(String msg) {
        System.out.println(msg);
        return ler.nextInt();
    }
    

    public static void exibir(
            double qtdCarne,
            double qtdLinguica,
            double qtdFrango,
            double custoCarne,
            double custoLinguica,
            double custoFrango,
            double custoTotal,
            double valorPorPessoa) {

        System.out.printf("\n-- RESULTADO");
        System.out.printf("\nQuantidades:\n");
        System.out.printf("Carne: %.1f kg - Linguiça: %.1f kg - Frango: %.1f kg\n\n", 
                          qtdCarne, qtdLinguica, qtdFrango);

        System.out.printf("Custo total:\n");
        System.out.printf("Carne: R$ %.2f - Linguiça: R$ %.2f - Frango: R$ %.2f\n\n", 
                          custoCarne, custoLinguica, custoFrango);

        System.out.printf("Custo total do churrasco: R$ %.2f\n", custoTotal);
        System.out.printf("Cada pessoa deve contribuir com: R$ %.2f\n", valorPorPessoa);
    }
}
