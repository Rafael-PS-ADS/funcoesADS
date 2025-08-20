import java.util.Scanner;

public class Ex3 {
    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("-- KART --");

        double pistaMetros = pedirDouble("Informe o tamanho da pista:");
        int voltas = pedirInt("Informe a quantidade de voltas:");
        double tempoVolta = pedirDouble("Informe o tempo da 1ª volta:");

        double percursoTotal = percursoCorrida(voltas, pistaMetros);
        double tempoTotal = estimarTempo(voltas, tempoVolta);

        exibir(percursoTotal, tempoTotal);
    }
    
    public static void exibir(double percursoTotal, double tempoTotal) {
        System.out.println();
        System.out.println("Análise Preditiva Concluída");
        System.out.printf("Distância total a ser percorrida: %.2f km.", percursoTotal);
        System.out.printf("\nPrevisão de conclusão: %.1f minutos.", tempoTotal);
    }
    
    public static double percursoCorrida(int voltas, double pistaMetros) {
        return voltas * pistaMetros / 1000;
    }

    public static double estimarTempo(int voltas, double tempoVolta) {
        return voltas * tempoVolta / 60;
    }

    public static int pedirInt(String msg) {
        System.out.println(msg);
        return ler.nextInt();
    }

    public static double pedirDouble(String msg) {
        System.out.println(msg);
        return ler.nextDouble();
    }
    

    
}